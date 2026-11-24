package com.example.carmaintencetracker

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.carmaintencetracker.ui.theme.CarMaintenceTrackerTheme
import java.math.BigDecimal
import java.text.NumberFormat
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CarMaintenceTrackerTheme {
                MaintenanceApp()
            }
        }
    }
}

// One record represents one completed maintenance service.
private data class ServiceRecord(
    val id: String,
    val service: String,
    val dateIso: String,
    val mileage: Int,
    val costCents: Long
)

@Composable
private fun MaintenanceApp() {
    val appContext = LocalContext.current.applicationContext
    val scope = rememberCoroutineScope()
    var screen by rememberSaveable { mutableStateOf("home") }
    var records by remember { mutableStateOf<List<ServiceRecord>>(emptyList()) }
    var loading by remember { mutableStateOf(true) }
    var saving by remember { mutableStateOf(false) }
    var loadError by remember { mutableStateOf<String?>(null) }
    var saveError by remember { mutableStateOf<String?>(null) }
    var reload by remember { mutableIntStateOf(0) }

    // Database operations run on an IO thread so the screen stays responsive.
    LaunchedEffect(reload) {
        loading = true
        loadError = null
        try {
            records = withContext(Dispatchers.IO) {
                ServiceDatabase(appContext).use { it.readServices() }
            }
        } catch (error: CancellationException) {
            throw error
        } catch (error: Exception) {
            Log.e("MaintenanceTracker", "Could not load services", error)
            loadError = "Could not load your records. Tap Retry."
        } finally {
            loading = false
        }
    }

    BackHandler(enabled = screen != "home") {
        if (!saving) screen = "home"
    }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        val contentModifier = Modifier.padding(innerPadding).consumeWindowInsets(innerPadding)
        if (loading || loadError != null) {
            Column(
                modifier = contentModifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(if (loading) "Loading your records..." else loadError.orEmpty())
                if (!loading) Button(onClick = { reload++ }) { Text("Retry") }
            }
        } else {
            when (screen) {
                "add" -> AddServiceScreen(
                    saving = saving,
                    saveError = saveError,
                    onBack = { screen = "home" },
                    onSave = { record ->
                        if (!saving) {
                            saving = true
                            saveError = null
                            scope.launch {
                                try {
                                    withContext(Dispatchers.IO) {
                                        ServiceDatabase(appContext).use { it.saveService(record) }
                                    }
                                    records = (listOf(record) + records.filter { it.id != record.id })
                                        .sortedByDescending { it.dateIso }
                                    screen = "history"
                                } catch (error: CancellationException) {
                                    throw error
                                } catch (error: Exception) {
                                    Log.e("MaintenanceTracker", "Could not save service", error)
                                    saveError = "Could not save this service. Please try again."
                                } finally {
                                    saving = false
                                }
                            }
                        }
                    },
                    modifier = contentModifier
                )
                "history" -> ServiceHistoryScreen(
                    records = records,
                    onBack = { screen = "home" },
                    onAdd = { saveError = null; screen = "add" },
                    modifier = contentModifier
                )
                else -> HomeScreen(
                    recordCount = records.size,
                    onAdd = { saveError = null; screen = "add" },
                    onHistory = { screen = "history" },
                    modifier = contentModifier
                )
            }
        }
    }
}

@Composable
private fun HomeScreen(
    recordCount: Int,
    onAdd: () -> Unit,
    onHistory: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text("Car Maintenance Tracker", style = MaterialTheme.typography.headlineMedium)
        Text("Your vehicle records and upcoming maintenance.")
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("My Vehicle", style = MaterialTheme.typography.titleLarge)
                Text("No vehicle added yet.")
                Text("Current mileage: Not entered")
                Text("Saved services: $recordCount")
            }
        }
        Button(onClick = onAdd, modifier = Modifier.fillMaxWidth()) { Text("Add Service") }
        OutlinedButton(onClick = onHistory, modifier = Modifier.fillMaxWidth()) {
            Text("Service History")
        }
        // Upcoming maintenance will be implemented in a later update.
        OutlinedButton(onClick = {}, enabled = false, modifier = Modifier.fillMaxWidth()) {
            Text("Upcoming Maintenance")
        }
    }
}

@Composable
private fun AddServiceScreen(
    saving: Boolean,
    saveError: String?,
    onBack: () -> Unit,
    onSave: (ServiceRecord) -> Unit,
    modifier: Modifier = Modifier
) {
    // Keep the draft if Android recreates the screen after rotation.
    val draftId = rememberSaveable { UUID.randomUUID().toString() }
    var service by rememberSaveable { mutableStateOf("") }
    var date by rememberSaveable { mutableStateOf(todayDate()) }
    var mileage by rememberSaveable { mutableStateOf("") }
    var cost by rememberSaveable { mutableStateOf("") }
    var validationError by rememberSaveable { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier.fillMaxSize().imePadding()
            .verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        TextButton(onClick = onBack, enabled = !saving) { Text("Back to Home") }
        Text("Add Service", style = MaterialTheme.typography.headlineMedium)
        Text("Record maintenance you have completed. All fields are required.")
        ServiceField("Service, such as Oil change", service, { service = it }, !saving)
        ServiceField("Date (MM/DD/YYYY)", date, { date = it }, !saving)
        ServiceField("Mileage at service", mileage, { mileage = it }, !saving, KeyboardType.Number)
        ServiceField("Cost (USD), such as 49.99", cost, { cost = it }, !saving, KeyboardType.Decimal)

        val errorMessage = validationError ?: saveError
        if (errorMessage != null) Text(errorMessage, color = MaterialTheme.colorScheme.error)
        Button(
            onClick = {
                try {
                    val record = makeServiceRecord(draftId, service, date, mileage, cost)
                    validationError = null
                    onSave(record)
                } catch (error: IllegalArgumentException) {
                    validationError = error.message
                }
            },
            enabled = !saving,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (saving) "Saving..." else "Save Service")
        }
    }
}

@Composable
private fun ServiceField(
    label: String,
    value: String,
    onChange: (String) -> Unit,
    enabled: Boolean,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        label = { Text(label) },
        enabled = enabled,
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
private fun ServiceHistoryScreen(
    records: List<ServiceRecord>,
    onBack: () -> Unit,
    onAdd: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            TextButton(onClick = onBack) { Text("Back to Home") }
            Text("Service History", style = MaterialTheme.typography.headlineMedium)
        }
        item {
            Button(onClick = onAdd, modifier = Modifier.fillMaxWidth()) { Text("Add Service") }
        }
        if (records.isEmpty()) {
            item { Text("No services saved yet. Tap Add Service to record your first one.") }
        }
        items(records, key = { it.id }) { record ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(record.service, style = MaterialTheme.typography.titleLarge)
                    Text("Date: ${displayDate(record.dateIso)}")
                    Text("Mileage: ${NumberFormat.getIntegerInstance(Locale.US).format(record.mileage)} miles")
                    Text("Cost: ${NumberFormat.getCurrencyInstance(Locale.US).format(BigDecimal.valueOf(record.costCents, 2))}")
                }
            }
        }
    }
}

// Check input before writing a record. Money is stored as whole cents.
private fun makeServiceRecord(
    id: String,
    service: String,
    date: String,
    mileage: String,
    cost: String
): ServiceRecord {
    val cleanService = service.trim()
    require(cleanService.isNotEmpty()) { "Enter the service performed." }
    require(cleanService.length <= 100) { "Keep the service name to 100 characters or fewer." }

    val cleanDate = date.trim()
    require(Regex("[0-9]{2}/[0-9]{2}/[0-9]{4}").matches(cleanDate)) {
        "Enter the date as MM/DD/YYYY, such as 11/23/2026."
    }
    val parsedDate = try {
        SimpleDateFormat("MM/dd/yyyy", Locale.US).apply { isLenient = false }.parse(cleanDate)
    } catch (_: ParseException) {
        null
    }
    requireNotNull(parsedDate) { "Enter a real calendar date." }
    val dateIso = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(parsedDate)
    val todayIso = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
    require(dateIso <= todayIso) { "A completed service cannot have a future date." }

    val cleanMileage = mileage.trim()
    val miles = cleanMileage.toIntOrNull()
    require(miles != null && miles >= 0 && cleanMileage.all { it in '0'..'9' }) {
        "Enter mileage as a whole number, such as 55000, without commas."
    }

    val cleanCost = cost.trim()
    require(Regex("[0-9]{1,7}(\\.[0-9]{1,2})?").matches(cleanCost)) {
        "Enter a nonnegative cost like 49.99, without a dollar sign or commas."
    }
    val cents = cleanCost.toBigDecimal().movePointRight(2).longValueExact()
    return ServiceRecord(id, cleanService, dateIso, miles, cents)
}

private fun todayDate(): String = SimpleDateFormat("MM/dd/yyyy", Locale.US).format(Date())

private fun displayDate(dateIso: String): String {
    val parts = dateIso.split("-")
    return "${parts[1]}/${parts[2]}/${parts[0]}"
}

// SQLite stores records in the app's private storage on this device.
// Open and close the helper on an IO thread for each database operation.
private class ServiceDatabase(context: Context) :
    SQLiteOpenHelper(context, "car_maintenance.db", null, 1) {
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE service_records (
                id TEXT PRIMARY KEY NOT NULL,
                service TEXT NOT NULL,
                service_date TEXT NOT NULL,
                mileage INTEGER NOT NULL CHECK (mileage >= 0),
                cost_cents INTEGER NOT NULL CHECK (cost_cents >= 0)
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        // Add a migration here before increasing the database version.
        // Never drop the user's maintenance history to perform an upgrade.
        error("Database migration required from $oldVersion to $newVersion")
    }

    fun saveService(record: ServiceRecord) {
        val values = ContentValues().apply {
            put("id", record.id)
            put("service", record.service)
            put("service_date", record.dateIso)
            put("mileage", record.mileage)
            put("cost_cents", record.costCents)
        }
        // Reusing the draft ID avoids duplicate records when retrying a save.
        val result = writableDatabase.insertWithOnConflict(
            "service_records", null, values, SQLiteDatabase.CONFLICT_REPLACE
        )
        check(result != -1L) { "Could not save the service record" }
    }

    fun readServices(): List<ServiceRecord> {
        val records = mutableListOf<ServiceRecord>()
        readableDatabase.query(
            "service_records",
            arrayOf("id", "service", "service_date", "mileage", "cost_cents"),
            null, null, null, null, "service_date DESC, rowid DESC"
        ).use { cursor ->
            while (cursor.moveToNext()) {
                records.add(
                    ServiceRecord(
                        id = cursor.getString(0),
                        service = cursor.getString(1),
                        dateIso = cursor.getString(2),
                        mileage = cursor.getInt(3),
                        costCents = cursor.getLong(4)
                    )
                )
            }
        }
        return records
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    CarMaintenceTrackerTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            HomeScreen(0, {}, {}, Modifier.padding(innerPadding))
        }
    }
}

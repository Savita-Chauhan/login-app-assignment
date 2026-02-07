package com.example.loginapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

import androidx.room.Room
import com.example.loginapp.data.api.RetrofitClient
import com.example.loginapp.data.db.AppDatabase
import com.example.loginapp.data.entity.AgentEntity
import com.example.loginapp.ui.theme.LoginAppTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "login_database"
        ).build()

        setContent {
            LoginAppTheme {
                AppContent(db)
            }
        }
    }
}

@Composable
fun AppContent(db: AppDatabase) {
    var isLoggedIn by remember { mutableStateOf(false) }

    if (isLoggedIn) {
        AdminPanelScreen(db)
    } else {
        LoginScreen(db) {
            isLoggedIn = true
        }
    }
}

@Composable
fun LoginScreen(
    db: AppDatabase,
    onLoginSuccess: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var mobile by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Agent Login", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = mobile,
            onValueChange = {
                mobile = it
                error = ""
            },
            label = { Text("Mobile Number") },
            isError = error.isNotEmpty()
        )

        if (error.isNotEmpty()) {
            Text(error, color = MaterialTheme.colorScheme.error)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            if (mobile.length != 10) {
                error = "Enter valid mobile number"
                return@Button
            }

            scope.launch {
                try {
                    val response = withContext(Dispatchers.IO) {
                        RetrofitClient.api.verifyAgent(mobile)
                    }

                    if (response.Success && response.Data.isNotEmpty()) {

                        val d = response.Data[0]

                        val agent = AgentEntity(
                            customerid = d.customerid,
                            customercode = d.customercode,
                            customername = d.customername,
                            gender = d.gender,
                            agencycode = d.agencycode,
                            personalcontact = d.personalcontact.toString(),
                            homecontact = d.homecontact?.toString(),
                            emailid = d.emailid,
                            address = d.address,
                            stateid = d.stateid,
                            cityid = d.cityid,
                            pincode = d.pincode,
                            birthdate = d.birthdate,
                            marriagedate = d.marriagedate,
                            category = d.category,
                            mdrttick = d.mdrttick,
                            businessprofile = d.businessprofile,
                            profilepicture = d.profilepicture,
                            licbranchid = d.licbranchid,
                            licdivisionentryid = d.licdivisionentryid,
                            password = d.password,
                            designation = d.designation,
                            club_member = d.club_member,
                            lifeinsurance = d.lifeinsurance,
                            nonlife = d.nonlife,
                            healthinsurance = d.healthinsurance,
                            mutualfunds = d.mutualfunds,
                            other = d.other,
                            website = d.website,
                            efrom = d.efrom,
                            edate = d.edate,
                            gst = d.gst,
                            fblink = d.fblink,
                            cityname = d.cityname,
                            statename = d.statename,
                            domain_name = d.domain_name,
                            bimacare_start_date = d.bimacare_start_date,
                            bimacare_end_date = d.bimacare_end_date
                        )

                        withContext(Dispatchers.IO) {
                            db.agentDao().insertAgent(agent)
                        }

                        Toast.makeText(context, "Login Success", Toast.LENGTH_LONG).show()
                        onLoginSuccess()

                    } else {
                        Toast.makeText(context, "Agent Not Found", Toast.LENGTH_LONG).show()
                    }

                } catch (e: Exception) {
                    Toast.makeText(
                        context,
                        "API Error: ${e.localizedMessage}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }

        }) {
            Text("Login")
        }
    }
}

@Composable
fun AdminPanelScreen(db: AppDatabase) {

    var agent by remember { mutableStateOf<AgentEntity?>(null) }

    LaunchedEffect(Unit) {
        agent = withContext(Dispatchers.IO) {
            db.agentDao().getLastAgent()
        }
    }

    if (agent == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    } else {
        AdminTable(agent!!)
    }
}

@Composable
fun AdminTable(agent: AgentEntity) {

    val fields = listOf(
        "Customer ID" to agent.customerid?.toString(),
        "Customer Code" to agent.customercode,
        "Name" to agent.customername,
        "Gender" to agent.gender,
        "Agency Code" to agent.agencycode,
        "Mobile" to agent.personalcontact,
        "Home Contact" to agent.homecontact,
        "Email" to agent.emailid,
        "Address" to agent.address,
        "City" to agent.cityname,
        "State" to agent.statename,
        "Pincode" to agent.pincode?.toString(),
        "Birth Date" to agent.birthdate,
        "Marriage Date" to agent.marriagedate,
        "Category" to agent.category,
        "Business Profile" to agent.businessprofile,
        "Designation" to agent.designation,
        "Club Member" to agent.club_member,
        "Website" to agent.website,
        "GST" to agent.gst,
        "Facebook" to agent.fblink,
        "Domain Name" to agent.domain_name,
        "Bimacare Start Date" to agent.bimacare_start_date,
        "Bimacare End Date" to agent.bimacare_end_date
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Text(
            text = "Agent Information",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {

                // 🔹 TEXT ROWS
                fields.forEach { (label, value) ->
                    if (!value.isNullOrBlank()) {
                        TableRow(label, value)
                    }
                }

                // 🔹 IMAGE ROW (INSIDE TABLE)
                if (!agent.profilepicture.isNullOrBlank()) {
                    TableImageRow("Profile Picture", agent.profilepicture)
                }
            }
        }
    }
}

// 🔹 TABLE ROW FOR TEXT
@Composable
fun TableRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = label,
            modifier = Modifier.weight(0.4f),
            fontWeight = FontWeight.Bold
        )
        Text(
            text = value,
            modifier = Modifier.weight(0.6f)
        )
    }
    Divider()
}

// 🔹 TABLE ROW FOR IMAGE
@Composable
fun TableImageRow(label: String, imageUrl: String?) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            modifier = Modifier.weight(0.4f),
            fontWeight = FontWeight.Bold
        )

        if (!imageUrl.isNullOrBlank()) {
            AsyncImage(
                model = imageUrl,
                contentDescription = "Profile Image",
                modifier = Modifier
                    .size(100.dp)
                    .weight(0.6f)
            )
        } else {
            Text(
                text = "N/A",
                modifier = Modifier.weight(0.6f)
            )
        }
    }
    Divider()
}







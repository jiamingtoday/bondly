package com.bondly.app.feature.onboarding

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun OnboardingScreen(onCardCreated: () -> Unit) {
    var myName by rememberSaveable { mutableStateOf("") }
    var partnerName by rememberSaveable { mutableStateOf("") }
    var relationshipDate by rememberSaveable { mutableStateOf("") }
    val canCreate = myName.isNotBlank() && partnerName.isNotBlank() && relationshipDate.isNotBlank()

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text("伴伴", style = MaterialTheme.typography.displaySmall)
        Text("用一分钟，留下一张属于你们的纪念卡。", style = MaterialTheme.typography.bodyLarge)
        OutlinedTextField(myName, { myName = it }, Modifier.fillMaxWidth(), label = { Text("我的昵称") })
        OutlinedTextField(partnerName, { partnerName = it }, Modifier.fillMaxWidth(), label = { Text("对方昵称") })
        OutlinedTextField(
            relationshipDate,
            { relationshipDate = it },
            Modifier.fillMaxWidth(),
            label = { Text("我们从哪天开始（例如 2025-05-20）") },
        )
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("纪念卡预览", style = MaterialTheme.typography.titleMedium)
                Text(if (canCreate) "$myName 与 $partnerName 的故事，从 $relationshipDate 开始。" else "填写三项信息，即可生成第一张卡。")
                Text("愿每一次相处，都有被好好记住的理由。", style = MaterialTheme.typography.bodyMedium)
            }
        }
        Button(onClick = onCardCreated, enabled = canCreate, modifier = Modifier.fillMaxWidth()) {
            Text("生成我的纪念卡")
        }
    }
}

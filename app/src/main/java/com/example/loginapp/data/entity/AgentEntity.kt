package com.example.loginapp.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "agent_table")
data class AgentEntity(
    @PrimaryKey
    val customerid: Int, // <- Int ko Long me change karo
    val customercode: String?,
    val customername: String?,
    val gender: String?,
    val agencycode: String?,
    val personalcontact: String?,
    val homecontact: String?,
    val emailid: String?,
    val address: String?,
    val stateid: Int?,
    val cityid: Int?,
    val pincode: Int?,
    val birthdate: String?,
    val marriagedate: String?,
    val category: String?,
    val mdrttick: Boolean?,
    val businessprofile: String?,
    val profilepicture: String?,
    val licbranchid: Int?,
    val licdivisionentryid: Int?,
    val password: String?,
    val designation: String?,
    val club_member: String?,
    val lifeinsurance: Boolean?,
    val nonlife: Boolean?,
    val healthinsurance: Boolean?,
    val mutualfunds: Boolean?,
    val other: Boolean?,
    val website: String?,
    val efrom: String?,
    val edate: String?,
    val gst: String?,
    val fblink: String?,
    val cityname: String?,
    val statename: String?,
    val domain_name: String?,
    val bimacare_start_date: String?,
    val bimacare_end_date: String?
)

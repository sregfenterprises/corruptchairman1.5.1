package com.sregfenterprises.corruptchairman.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.sregfenterprises.corruptchairman.data.Converters
import java.time.LocalDate

@Entity(tableName = "matches")
@TypeConverters(Converters::class)   // <-- use the correct converter class
data class Match(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val homeClubName: String,
    val awayClubName: String,
    val league: String,
    val date: LocalDate,      // match date
    val matchTime: String,    // NEW: match time
    val competitionType: CompetitionType,
    var homeGoals: Int? = null,
    var awayGoals: Int? = null,
    var played: Boolean = false,
    val week: Int = 1
)

enum class CompetitionType {
    LEAGUE,
    CUP,
    PRESEASON,
    POSTSEASON
}

package com.julian.wonderkidfc25

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import android.view.MenuItem

class MainActivity : AppCompatActivity(), BottomNavigationView.OnNavigationItemSelectedListener {

    companion object {
        const val INTENT_PARCELABLE = "OBJECT_INTENT"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val bottomNavigationView: BottomNavigationView = findViewById(R.id.bottom_navigation)
        bottomNavigationView.setOnNavigationItemSelectedListener(this)

        val wonderkidList = listOf(
            Wonderkid(
                imgWonderkid = R.drawable.jude,
                nameWonderkid = "Jude Bellingham",
                descWonderkid = arrayOf("Pace: 80", "Shooting: 83", "Passing: 81", "Dribbling: 87", "Defending: 78", "Physical: 83", "Potential: 92"),
                biography = "Jude Bellingham is an English professional footballer born on June 29, 2003, in Stourbridge, England. He began his career at Birmingham City and moved to Borussia Dortmund in 2020. Now playing for Real Madrid, he is regarded as one of the brightest young players in world football."
            ),
            Wonderkid(
                imgWonderkid = R.drawable.camavinga,
                nameWonderkid = "Eduardo Camavinga",
                descWonderkid = arrayOf("Pace: 82", "Shooting: 75", "Passing: 80", "Dribbling: 84", "Defending: 79", "Physical: 80", "Potential: 88"),
                biography = "Eduardo Camavinga, born in Angola and raised in France, is known for his versatility and technical ability. After debuting at Rennes, he moved to Real Madrid, where he continues to impress with his maturity in midfield."
            ),
            Wonderkid(
                imgWonderkid = R.drawable.wirtz,
                nameWonderkid = "Florian Wirtz",
                descWonderkid = arrayOf("Pace: 79", "Shooting: 81", "Passing: 83", "Dribbling: 88", "Defending: 72", "Physical: 76", "Potential: 91"),
                biography = "Florian Wirtz is a German footballer with exceptional dribbling and passing abilities. After starting his career at FC Köln, he moved to Bayer Leverkusen, where he has become one of the Bundesliga’s brightest young talents."
            ),
            Wonderkid(
                imgWonderkid = R.drawable.doku,
                nameWonderkid = "Jeremy Doku",
                descWonderkid = arrayOf("Pace: 90", "Shooting: 78", "Passing: 76", "Dribbling: 89", "Defending: 70", "Physical: 75", "Potential: 88"),
                biography = "Jeremy Doku is a Belgian winger known for his explosive pace and dribbling skills. After coming through the youth ranks at Anderlecht, he moved to Rennes, where his potential continues to shine in Ligue 1."
            ),
            Wonderkid(
                imgWonderkid = R.drawable.gavi,
                nameWonderkid = "Pablo Gavi",
                descWonderkid = arrayOf("Pace: 81", "Shooting: 79", "Passing: 82", "Dribbling: 85", "Defending: 77", "Physical: 74", "Potential: 87"),
                biography = "Gavi is a Spanish wonderkid known for his technical ability, quick feet, and intelligence on the ball. Playing for FC Barcelona, he has already made a significant impact despite his young age."
            ),
            Wonderkid(
                imgWonderkid = R.drawable.gravenberch,
                nameWonderkid = "Ryan Gravenberch",
                descWonderkid = arrayOf("Pace: 78", "Shooting: 80", "Passing: 83", "Dribbling: 81", "Defending: 74", "Physical: 79", "Potential: 87"),
                biography = "Ryan Gravenberch is a Dutch midfielder with an excellent range of passing and vision. After playing for Ajax, he joined Bayern Munich in 2022, where he has continued to develop as one of the brightest midfield talents in Europe."
            ),
            Wonderkid(
                imgWonderkid = R.drawable.musiala,
                nameWonderkid = "Jamal Musiala",
                descWonderkid = arrayOf("Pace: 85", "Shooting: 78", "Passing: 81", "Dribbling: 90", "Defending: 70", "Physical: 72", "Potential: 91"),
                biography = "Jamal Musiala is a German-English attacking midfielder with superb dribbling and flair. A product of Bayern Munich’s youth academy, he has been a key figure for both Bayern and the German national team."
            ),
            Wonderkid(
                imgWonderkid = R.drawable.pedri,
                nameWonderkid = "Pedri",
                descWonderkid = arrayOf("Pace: 80", "Shooting: 77", "Passing: 85", "Dribbling: 88", "Defending: 72", "Physical: 70", "Potential: 89"),
                biography = "Pedri is a Spanish prodigy with incredible vision and dribbling skills. Playing for FC Barcelona, he is already considered one of the best young midfielders in the world, despite his young age."
            ),
            Wonderkid(
                imgWonderkid = R.drawable.warren,
                nameWonderkid = "Warren Zaire-Emery",
                descWonderkid = arrayOf("Pace: 84", "Shooting: 76", "Passing: 78", "Dribbling: 80", "Defending: 73", "Physical: 77", "Potential: 87"),
                biography = "Warren Zaire-Emery is a French defensive midfielder known for his tenacity and leadership on the pitch. Playing for Paris Saint-Germain, he is regarded as one of the brightest young midfielders in Ligue 1."
            ),
            Wonderkid(
                imgWonderkid = R.drawable.gvardiol,
                nameWonderkid = "Josko Gvardiol",
                descWonderkid = arrayOf("Pace: 75", "Shooting: 70", "Passing: 72", "Dribbling: 76", "Defending: 88", "Physical: 84", "Potential: 88"),
                biography = "Josko Gvardiol is a Croatian professional footballer known for his defensive solidity and composure on the ball. After impressing at Dinamo Zagreb and RB Leipzig, he joined Manchester City in 2023."
            ),
            Wonderkid(
                imgWonderkid = R.drawable.locked,
                nameWonderkid = "Special Character",
                descWonderkid = arrayOf("Pace: ??", "Shooting: ??", "Passing: ??", "Dribbling: ??", "Defending: ??", "Physical: ??", "Potential: ??"),
                biography = "Known only by their enigmatic presence, this mysterious athlete is a master of every sport they touch. Whether on the football pitch, the basketball court, or the racing track, their unparalleled skill and instinct dominate every competition. They seem to possess an innate understanding of the game, adapting seamlessly and outperforming even seasoned professionals."
            )
        )

        val recyclerView = findViewById<RecyclerView>(R.id.rv_player)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.setHasFixedSize(true)
        recyclerView.adapter = WonderkidAdapter(this, wonderkidList) { wonderkid ->
            val intent = Intent(this, DetailWonderkidActivity::class.java)
            intent.putExtra(INTENT_PARCELABLE, wonderkid)
            startActivity(intent)
        }

    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.nav_about_me -> {
                startActivity(Intent(this, AboutMeActivity::class.java))
                true
            }
            else -> false
        }
    }
}

package com.example.merrydays

import android.content.Context
import androidx.core.content.edit


//  CONTENT TYPES

sealed interface DoorContent {
    val title: String
}

/**
 * A photo. Put the image file in app/src/main/res/drawable/ and write its
 * file name WITHOUT the extension, e.g. "day_03_photo" for day_03_photo.jpg.
 * File names must be lowercase, with only letters, numbers and underscores.
 */
data class Photo(
    override val title: String,
    val imageName: String,
    val caption: String
) : DoorContent

data class Video(
    override val title: String,
    val description: String,
    val url: String
) : DoorContent

data class Playlist(
    override val title: String,
    val description: String,
    val url: String,
    val platform: String = "YouTube Music"
) : DoorContent

data class QuizQuestion(
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String? = null
)

data class Quiz(
    override val title: String,
    val questions: List<QuizQuestion>
) : DoorContent

data class Joke(
    override val title: String,
    val setup: String,
    val punchline: String
) : DoorContent


data class Challenge(
    override val title: String,
    val task: String
) : DoorContent


val doorContents: List<DoorContent> = listOf(

    // ---- Day 1 ----
    Photo(
        title = "A favourite memory",
        imageName = "day_01_photo",
        caption = "Welcome to our family advent calendar! To start of this magic journey here's " +
                "one of my favorite Christmas memories"
    ),

    // ---- Day 2 ----
    Joke(
        title = "Today's giggle",
        setup = "What do you call Santa when he stops moving?",
        punchline = "Santa Pause!"
    ),

    // ---- Day 3 ----
    Photo(
        title = "A favourite memory",
        imageName = "day_03_photo",
        caption = "Add your own family photo and write a caption here."
    ),

    // ---- Day 4 ----
    Quiz(
        title = "Christmas trivia",
        questions = listOf(
            QuizQuestion(
                question = "Which country is traditionally credited with starting the Christmas tree tradition?",
                options = listOf("Germany", "Canada", "Japan", "Brazil"),
                correctIndex = 0,
                explanation = "Decorated fir trees became a custom in Germany."
            ),
            QuizQuestion(
                question = "Which plant do people traditionally kiss under at Christmas?",
                options = listOf("Holly", "Mistletoe", "Ivy", "Poinsettia"),
                correctIndex = 1
            ),
            QuizQuestion(
                question = "How many gifts are given in total in \"The Twelve Days of Christmas\"?",
                options = listOf("78", "144", "364", "12"),
                correctIndex = 2,
                explanation = "1 + 2 + ... + 12 gifts per day adds up to 78, but with all the repeats it's 364!"
            )
        )
    ),

    // ---- Day 5 ----
    Playlist(
        title = "Cosy Christmas songs",
        description = "Put this on while you decorate, cook or wrap presents.",
        url = "https://open.spotify.com/search/christmas",
        platform = "Spotify"
    ),

    // ---- Day 6 ----
    Challenge(
        title = "Today's mission",
        task = "Send a Christmas message to someone you haven't talked to in a while."
    ),

    // ---- Day 7 ----
    Video(
        title = "Fireside time",
        description = "A cosy video to watch with a hot chocolate.",
        url = "https://www.youtube.com/results?search_query=christmas+fireplace"
    ),

    // ---- Day 8 ----
    Joke(
        title = "Today's giggle",
        setup = "Why did Santa's helper see the doctor?",
        punchline = "Because he had low elf-esteem!"
    ),

    // ---- Day 9 ----
    Joke(
        title = "Today's giggle (dad joke edition)",
        setup = "I bought my wife a fridge for Christmas.",
        punchline = "I can't wait to see her face light up when she opens it."
    ),

    // ---- Day 10 ----
    Photo(
        title = "A favourite memory",
        imageName = "day_01_photo",
        caption = "Welcome to our family advent calendar! To start of this magic journey here's " +
                "one of my favorite Christmas memories"
    ),

    // ---- Day 11 ----
    Photo(
        title = "Throwback",
        imageName = "day_11_photo",
        caption = "Another memory from the family album."
    ),

    // ---- Day 12 ----
    Quiz(
        title = "Reindeer quiz",
        questions = listOf(
            QuizQuestion(
                question = "Which of these is NOT one of Santa's original eight reindeer?",
                options = listOf("Dasher", "Prancer", "Rudolph", "Vixen"),
                correctIndex = 2,
                explanation = "Rudolph joined the team later, in a story from 1939."
            ),
            QuizQuestion(
                question = "What colour are traditional holly berries?",
                options = listOf("Blue", "Red", "Yellow", "White"),
                correctIndex = 1
            )
        )
    ),

    // ---- Day 13 ----
    Challenge(
        title = "Today's mission",
        task = "Learn one new Christmas song and sing it out loud. Bonus points if someone hears you."
    ),

    // ---- Day 14 ----
    Video(
        title = "Movie night idea",
        description = "A short festive clip to get you in the mood.",
        url = "https://www.youtube.com/results?search_query=christmas+short+film"
    ),

    // ---- Day 15 ----
    Playlist(
        title = "Family favourites",
        description = "The songs that sound like Christmas at our house.",
        url = "https://open.spotify.com/search/classic%20christmas",
        platform = "Spotify"
    ),

    // ---- Day 16 ----
    Photo(
        title = "A favourite memory",
        imageName = "day_01_photo",
        caption = "Welcome to our family advent calendar! To start of this magic journey here's " +
                "one of my favorite Christmas memories"
    ),

    // ---- Day 17 ----
    Joke(
        title = "Today's giggle",
        setup = "What did one snowman say to the other?",
        punchline = "Do you smell carrots?"
    ),

    // ---- Day 18 ----
    Joke(
        title = "Today's giggle",
        setup = "Why did Santa go to music school?",
        punchline = "To improve his wrapping skills!"
    ),

    // ---- Day 19 ----
    Photo(
        title = "Look how we've grown",
        imageName = "day_19_photo",
        caption = "Add a funny old photo here."
    ),

    // ---- Day 20 ----
    Challenge(
        title = "Today's mission",
        task = "Write down three things that made you smile this year."
    ),

    // ---- Day 21 ----
    Quiz(
        title = "Festive mixed bag",
        questions = listOf(
            QuizQuestion(
                question = "What is the name of the Grinch's dog?",
                options = listOf("Rex", "Max", "Buddy", "Cindy"),
                correctIndex = 1
            ),
            QuizQuestion(
                question = "Which famous poem begins \"'Twas the night before Christmas\"?",
                options = listOf(
                    "A Visit from St. Nicholas",
                    "The Snow Man",
                    "A Christmas Carol",
                    "The Night Before"
                ),
                correctIndex = 0
            ),
            QuizQuestion(
                question = "The poinsettia, a popular Christmas plant, originally comes from which country?",
                options = listOf("Norway", "Mexico", "Australia", "India"),
                correctIndex = 1
            )
        )
    ),

    // ---- Day 22 ----
    Video(
        title = "A little warmth",
        description = "Something to watch while you wrap the last presents.",
        url = "https://www.youtube.com/results?search_query=christmas+carols"
    ),

    // ---- Day 23 ----
    Playlist(
        title = "Christmas Eve eve",
        description = "A calm playlist for the evening before the big day.",
        url = "https://open.spotify.com/search/calm%20christmas",
        platform = "Spotify"
    ),

    // ---- Day 24 ----
    Photo(
        title = "A favourite memory",
        imageName = "day_01_photo",
        caption = "Welcome to our family advent calendar! To start of this magic journey here's " +
                "one of my favorite Christmas memories"
    ),
)


//  REMEMBERING WHICH DOORS WERE OPENED (survives closing the app)

private const val PREFS_NAME = "merry_days"
private const val KEY_OPENED = "opened_days"

fun loadOpenedDays(context: Context): List<Int> =
    context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        .getStringSet(KEY_OPENED, emptySet())
        .orEmpty()
        .mapNotNull { it.toIntOrNull() }

fun saveOpenedDays(context: Context, days: List<Int>) {
    context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit {
        putStringSet(KEY_OPENED, days.map { it.toString() }.toSet())
    }
}
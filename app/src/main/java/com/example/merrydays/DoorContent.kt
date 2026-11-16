package com.example.merrydays

import android.content.Context
import androidx.core.content.edit

// =====================================================================
//  CONTENT TYPES
//  Every door holds one of these. Add new types here (and a matching
//  view in ContentViews.kt) if you think of more fun things.
// =====================================================================

sealed interface DoorContent {
    val title: String
}

data class Letter(
    override val title: String,
    val message: String,
    val from: String
) : DoorContent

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


// =====================================================================
//  THE 24 DOORS
//  Edit this list: the first entry is door 1, the last is door 24.
//  Everything below is sample content, so replace it with your own!
// =====================================================================

val doorContents: List<DoorContent> = listOf(

    // ---- Day 1 ----
    Letter(
        title = "Welcome!",
        message = "Welcome to our family advent calendar!\n\n" +
                "Every day until Christmas there is a new door to open, with a " +
                "little surprise behind it: letters, photos, songs, quizzes and more.\n\n" +
                "Take a moment each day, make a warm drink, and enjoy it.",
        from = "With love"
    ),

    // ---- Day 2 ----
    Joke(
        title = "Today's giggle",
        setup = "What do you call a snowman with a six-pack?",
        punchline = "An abdominal snowman!"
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
        setup = "Why did the Christmas tree go to the barber?",
        punchline = "It needed to be trimmed!"
    ),

    // ---- Day 9 ----
    Joke(
        title = "Today's giggle",
        setup = "Why did the Christmas tree go to the barber?",
        punchline = "It needed to be trimmed!"
    ),

    // ---- Day 10 ----
    Letter(
        title = "A little note",
        message = "I hope your day is going well.\n\n" +
                "Whatever is on your to-do list today, remember to slow down and " +
                "enjoy something small: a song, a walk, a piece of chocolate.",
        from = "Thinking of you"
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
    Letter(
        title = "Something I'm grateful for",
        message = "This year I'm especially grateful for the small moments: " +
                "long phone calls, shared meals and silly jokes.\n\n" +
                "Thank you for being part of them.",
        from = "Love"
    ),

    // ---- Day 17 ----
    Joke(
        title = "Today's giggle",
        setup = "What does Santa say when he walks into a room?",
        punchline = "Ho ho hold on, where's the cookie?"
    ),

    // ---- Day 18 ----
    Joke(
        title = "Today's giggle",
        setup = "What does Santa say when he walks into a room?",
        punchline = "Ho ho hold on, where's the cookie?"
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
    Letter(
        title = "Merry Christmas!",
        message = "You made it to the last door!\n\n" +
                "Thank you for opening every one of them with me. " +
                "I hope this Christmas is full of warmth, laughter and good food.\n\n" +
                "See you at the table.",
        from = "Merry Christmas, with all my love"
    )
)

// =====================================================================
//  REMEMBERING WHICH DOORS WERE OPENED (survives closing the app)
// =====================================================================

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
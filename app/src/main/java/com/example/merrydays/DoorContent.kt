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
    val videoName: String,
    val aspectRatio: Float = 16f / 9f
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

    // ---- Day 1  ----
    Photo(
        title = "An early Christmas memory",
        imageName = "day_01_photo",
        caption = "Welcome to our family advent calendar! " +
                "Every journey starts somewhere, and ours starts with this photo. " +
                "Can you remember when it was taken?"
    ),

    // ---- Day 2 ----
    Joke(
        title = "Today's giggle",
        setup = "What do you call Santa when he stops moving?",
        punchline = "Santa Pause!"
    ),

    // ---- Day 3 ----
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
                question = "What do many families in Japan traditionally eat on Christmas?",
                options = listOf("Sushi", "Pizza", "Roast turkey", "Fried chicken"),
                correctIndex = 3,
                explanation = "A famous fried chicken advertising campaign in the 1970s turned it into a Christmas tradition."
            ),
            QuizQuestion(
                question = "In Charles Dickens' \"A Christmas Carol\", who is Scrooge's old business partner who returns as a ghost?",
                options = listOf("Bob Cratchit", "Jacob Marley", "Mr. Fezziwig", "Tiny Tim"),
                correctIndex = 1,
                explanation = "Jacob Marley's ghost warns Scrooge that three spirits will visit him."
            ),
            QuizQuestion(
                question = "In which country is Santa Claus Village, right on the Arctic Circle?",
                options = listOf("Finland", "Norway", "Sweden", "Iceland"),
                correctIndex = 0,
                explanation = "Santa Claus Village is in Rovaniemi, in Finnish Lapland, and you can visit it all year round."
            )
        )
    ),

    // ---- Day 4 ----
    Photo(
        title = "Before my time",
        imageName = "day_04_photo",
        caption = "Christmas without me. " +
                "Surprisingly, they still looked happy."
    ),

    // ---- Day 5 ----
    Playlist(
        title = "Alexa play \"It's beginning to look a lot like Christmas\"",
        description = "Put this on while you decorate, cook or wrap presents.",
        url = "https://music.youtube.com/playlist?list=PLVaVpzBQzZAs&si=KM5zYey3i0K-q4HM&drli=1",
        platform = "Youtube Music"
    ),

    // ---- Day 6 ----
    Quiz(
        title = "Saint Nicholas quiz",
        questions = listOf(
            QuizQuestion(
                question = "Where was Nicholas a bishop?",
                options = listOf("Rome, Italy", "Athens, Greece", "Myra, in present-day Turkey", "Bethlehem"),
                correctIndex = 2,
                explanation = "He lived in the 4th century and was the Bishop of Myra, a town in what is now Turkey."
            ),
            QuizQuestion(
                question = "What do children traditionally put out on the evening of December 5, hoping to find treats in the morning?",
                options = listOf("A plate of cookies", "A Christmas tree", "A candle in the window", "Their boots or shoes"),
                correctIndex = 3,
                explanation = "Children clean their boots or shoes and leave them by the door or window for Saint Nicholas to fill."
            ),
            QuizQuestion(
                question = "According to legend, how did Nicholas secretly help a poor family with three daughters?",
                options = listOf(
                    "He gave them his house",
                    "He threw bags of gold coins through their window",
                    "He taught them to farm",
                    "He baked them bread every day"
                ),
                correctIndex = 1,
                explanation = "The story says the coins landed in shoes or stockings drying by the fire, which is where the custom of filling them comes from."
            ),
            QuizQuestion(
                question = "Which of these groups is Saint Nicholas the patron saint of?",
                options = listOf("Astronomers", "Children", "Gardeners", "Painters"),
                correctIndex = 1,
                explanation = "He is the patron saint of children, and also of sailors."
            ),
            QuizQuestion(
                question = "In Alpine countries, which scary figure traditionally accompanies Saint Nicholas?",
                options = listOf("The Grinch", "Krampus", "Jack Frost", "Rudolph"),
                correctIndex = 1,
                explanation = "Krampus is a horned creature said to scare naughty children, while Saint Nicholas rewards the good ones."
            )
        )
    ),

    // ---- Day 7 ----
    Video(
        title = "Fireside time",
        description = "A little message for you.",
        videoName = "day_07_video"
    ),

    // ---- Day 8 ----
    Challenge(
        title = "Today's mission",
        task = "Learn one new Christmas song and sing it out loud. Bonus points if someone hears you."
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
    Challenge(
        title = "Today's mission",
        task = "Learn one new Christmas song and sing it out loud. Bonus points if someone hears you."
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
    Photo(
        title = "A favourite memory",
        imageName = "day_01_photo",
        caption = "Welcome to our family advent calendar! To start of this magic journey here's " +
                "one of my favorite Christmas memories"
    ),
    // ---- Day 14 ----
    Video(
        title = "Fireside time",
        description = "A little message for you.",
        videoName = "day_07_video"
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
    Video(
        title = "Fireside time",
        description = "A little message for you.",
        videoName = "day_07_video"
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
    Photo(
        title = "A favourite memory",
        imageName = "day_01_photo",
        caption = "Welcome to our family advent calendar! To start of this magic journey here's " +
                "one of my favorite Christmas memories"
    ),

    // ---- Day 23 ----
    Video(
        title = "Fireside time",
        description = "A little message for you.",
        videoName = "day_07_video"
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
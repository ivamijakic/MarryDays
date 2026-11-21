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
        title = "Winter memories",
        description = "A little moment from our ski trip to Jahorina." +
        "Warning: it may make you want to go back.",
        videoName = "day_07_video"
    ),

    // ---- Day 8 ----
    Challenge(
        title = "Memory lane",
        task = "Dig up your favourite Christmas memory and share it with the family. " +
                "Bonus points for photos, funny details or making someone laugh until they cry."
    ),

    // ---- Day 9 ----
    Joke(
        title = "Today's giggle (dad joke edition)",
        setup = "I bought my wife a fridge for Christmas.",
        punchline = "I can't wait to see her face light up when she opens it."
    ),

    // ---- Day 10 ----
    Photo(
        title = "Our favorite people",
        imageName = "day_10_photo",
        caption = "Christmas has a way of bringing us all to the same table, " +
                "in person or in our hearts. " +
                "This is what Christmas is really about! \uD83D\uDC9B"
    ),

    // ---- Day 11 ----
    Challenge(
        title = "Gratitude list",
        task = "Write down three things you are grateful for this year. " +
                "Keep it small or go big, whatever comes to mind."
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
            ),
            QuizQuestion(
                question = "What is the name of Kristoff's reindeer in the film \"Frozen\"?",
                options = listOf("Olaf", "Hans", "Marshmallow", "Sven"),
                correctIndex = 3,
                explanation = "Sven is Kristoff's loyal reindeer friend."
            ),
            QuizQuestion(
                question = "What do reindeer mostly eat in winter?",
                options = listOf("Lichen", "Carrots", "Hay", "Fish"),
                correctIndex = 0,
                explanation = "Reindeer dig through the snow to find lichen, a moss-like growth that is their main winter food."
            ),
            QuizQuestion(
                question = "What colour do reindeer eyes change to in winter?",
                options = listOf("Red", "Blue", "Green", "Purple"),
                correctIndex = 1,
                explanation = "Their eyes shift from golden in summer to blue in winter, which helps them see in the dark months."
            ),
            QuizQuestion(
                question = "Which reindeer are more likely to still have their antlers at Christmas?",
                options = listOf("Females", "Adult males", "Neither", "Only baby reindeer"),
                correctIndex = 0,
                explanation = "Adult males usually shed their antlers in late autumn or early winter, but females keep theirs through the winter. So Santa's antlered team is probably all female!"
            ),
            QuizQuestion(
                question = "In North America, wild reindeer are usually called what?",
                options = listOf("Elk", "Moose", "Bison", "Caribou"),
                correctIndex = 3,
                explanation = "Reindeer and caribou are the same species. Europeans say reindeer, North Americans say caribou."
            )
        )
    ),

    // ---- Day 13 ----
    Photo(
        title = "Santa's Helper!",
        imageName = "day_13_photo",
        caption = "Breaking news: Santa’s favorite elf actually lives in our house.\n" +
                "\n" +
                "Still waiting on my presents, though. 😂❤️\n",
    ),
    // ---- Day 14 ----
    Joke(
        title = "Today's giggle",
        setup = "Why is it getting harder to buy Advent calendars?",
        punchline = "Their days are numbered."
    ),

    // ---- Day 15 ----
    Challenge(
        title = "Joke battle",
        task = "Find a Christmas or winter joke and tell it to someone, " +
                "then ask them to tell you one back. The funniest one wins."
    ),

    // ---- Day 16 ----
    Photo(
        title = "Squished by love",
        imageName = "day_16_photo",
        caption = "Christmas number two for me, and I had already worked out " +
                "that a big sister is the comfiest thing under the tree."
    ),

    // ---- Day 17 ----
    Joke(
        title = "Today's giggle",
        setup = "What did one snowman say to the other?",
        punchline = "Do you smell carrots?"
    ),

    // ---- Day 18 ----
    Video(
        title = "Graceful as a snowflake",
        description = "Some people ski. Some people tumble with style. " +
                "Press play for a masterclass in the second one.",
        videoName = "day_18_video"
    ),

    // ---- Day 19 ----
    Photo(
        title = "Snow much style",
        imageName = "day_19_photo",
        caption = "Maja and the tallest snowman of winter 2005"
    ),

    // ---- Day 20 ----
    Challenge(
        title = "Then and now",
        task = "Find an old family photo and recreate it as closely as you can, " +
                "with the same poses and the same faces. " +
                "Share the before and after with the family."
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
        title = "Throwback to our first Christmas together",
        imageName = "day_22_photo",
        caption = "My very first Christmas! ❤\uFE0F\n" +
                "\n" +
                "A little throwback to where my Christmas memories began. " +
                "Looking at this photo now, it's lovely to think of all the " +
                "Christmases we've shared since then and all the memories still " +
                "waiting to be made."
    ),

    // ---- Day 23 ----
    Video(
        title = "Ice Time\uFE0F",
        description = "A little Christmas fun, lots of laughter, and a few questionable" +
                " skating skills! One more lovely memory of us spending time together. " +
                "Couldn't ask for better company this Christmas Eve.",
        videoName = "day_23_video"
    ),

    // ---- Day 24 ----
    Photo(
        title = "It's almost Christmas time!",
        imageName = "day_24_photo",
        caption = "Merry Christmas Eve, my favorite people! ❤️\n" +
                "\n" +
                "We’ve officially reached the final door of our Advent calendar, and I found the perfect photo to close out the countdown—little me, dressed as an angel. 😇\n" +
                "\n" +
                "Putting these memories together has been my favorite gift to make this year. Thank you for the laughter, the love, and a lifetime of moments worth reliving. I'm so grateful to have you all.\n" +
                "\n" +
                "Wishing you the coziest Christmas Eve tonight and the happiest Christmas tomorrow. Love you all so much! ❤️\n",
    )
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
package com.example.mdi2_101_challenges

fun main(){
//    val schoolName = "SDGKU"
//    var myAge = 20
//
//    println(schoolName)
//    println(myAge)
//
//    myAge = 21
//    println(myAge)

    // Challenge 1
    println("----Challenge 1----")
    val country = "Mexico"
    var course = "MDI2 101: Introduction to Android Development"

    println(country)
    println(course)

    val birthYear = 2004
    var favoriteFood = "pizza"

    println(birthYear)
    println(favoriteFood)

    favoriteFood = "hamburger"
    println(favoriteFood)

    // String is text
//    val fullName = "Christian Bonilla"
//    println(fullName)

    // Boolean stores two possible values: true or false
//    val isVerified = true
//    println(isVerified)

    // Float and double
//    val productPrice = 19.99f
//    val rating = 4.8
//
//    println(productPrice)
//    println(rating)

    // A list stores multiple values
//    val colors: List<String> = listOf("Red", "Blue", "Green", "Purple")
//    println(colors)

    // Challenge 2
    println("----Challenge 2----")
    val name = "Chris"
    val cohort = 7
    val school = "SDGKU"
    val height = 5.8f
    val favoriteMobileApps: List<String> = listOf("Youtube", "Facebook", "Messenger")

    println("Name: $name")
    println("Cohort: $cohort")
    println("School: $school")
    println("Height: $height")
    println("Favorite Mobile Apps: $favoriteMobileApps")

    // String templates
//    println("My name is $name and I'm $myAge years old.")

    // Challenge 3
    println("----Challenge 3----")
    val favoriteVideoGame = "GTA V"
    val favoriteColor = "black"
    val city = "Tecate"
    val pet = "cat"

    println("My favorite videogame is $favoriteVideoGame")
    println("My favorite color is $favoriteColor")
    println("My city is $city")
    println("My pet is a $pet")

//    myAge = 20
//    if(myAge >= 21) {
//        println("Adult")
//    } else {
//        println("Minor")
//    }
//
//    val grade = "B"
//    when(grade) {
//        "A" -> println("Excellent")
//        "B" -> println("Good")
//        "C" -> println("Average")
//        "D" -> println("Keep improving")
//    }

    // For loop
//    for(i in 1..5) {
//        println("Number: $i")
//    }

    // Loop through a list
//    val students: List<String> = listOf("Ray", "Tom", "Christian", "Eduardo", "Gabriel")
//    for(student in students) {
//        println(student)
//    }

    // Challenge 4
    println("----Challenge 4----")
    val number = -1
    if (number < 0) {
            println("$number is a negative number")
    } else if (number > 0) {
        println("$number is a positive number")
    } else {
        println("$number is zero")
    }

    for(i in 1..10) {
        print("$i ")
    }
    println()

    val subjects: List<String> = listOf("Math", "English", "History")
    for(subject in subjects) {
       print("$subject ")
    }
    println()

    // Challenge 5
    println("----Challenge 5----")
    val gpa = 2.0

    if (gpa >= 2) {
        println("Pass")
    } else {
        println("Fail")
    }

    when (gpa) {
        in 3.5..4.0 -> println("A")
        in 3.0..3.49 -> println("B")
        in 2.5..2.99 -> println("C")
        in 2.0..2.49 -> println("D")
        else -> println("F")
    }
}
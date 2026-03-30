# Motor Part Shop System - 4

## Project Description
This system manages motor parts using object-oriented principles. It now supports dynamic user input and data persistence.

## New Features
* Collections:Uses an `ArrayList` to store and manage multiple part objects in memory.
* File Storage:Saves and loads data from `inventory.txt` so information is not lost when the program closes.

## Error Handling
* Exceptions: Uses a `try-catch` block to handle `NumberFormatException` if a user types letters instead of a price.
* Resource Management:Uses a `finally` block to safely close the Scanner and save data.

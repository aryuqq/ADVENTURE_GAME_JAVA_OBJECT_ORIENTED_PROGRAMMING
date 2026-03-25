# League of Warriors – GUI Version (Part II)

## Overview

This project represents the second part of the **League of Warriors** assignment, where the initial text-based adventure game was extended into a graphical user interface (GUI) application.

The focus of this stage was on building an interactive and visually appealing interface while integrating the game logic implemented in Part I.

---

## Development Time

* Total time: ~5 days

---

## Features & Implementation

### Game Interface (GameInterfata)

* Designed the main game board using a grid of buttons for a more modern look
* Integrated movement controls with previously implemented game logic
* Fixed an issue where the character position was not updating correctly (caused by the board not refreshing)
* Added UI elements:

  * XP and Level labels
  * Health bar (progress bar)
  * Mana bar (progress bar)

---

### Start Page (Login)

* Implemented a login interface
* Focused on layout alignment of:

  * labels
  * text fields
* Created a login button that transitions to the character selection screen

---

### Character Selection Page

* Built a UI for selecting characters
* Challenges:

  * arranging panels correctly inside the frame
  * achieving a clean and balanced layout
* Added:

  * character images (sourced from Pinterest)
  * scroll functionality for better navigation
* Selecting a character opens the game board

---

### Portal

* Implemented a portal screen with:

  * animated GIF
  * "Next Level" button
* Functionality:

  * advances to the next level
  * regenerates the board
  * increases level and experience

---

### Sanctuary

* Similar structure to the portal
* Includes:

  * GIF animation
  * "Continue" button
* Effect:

  * restores health and mana to maximum
  * returns player to the game board

---

### Enemy Frame

* Most complex part of the project
* Challenges:

  * UI alignment of elements
  * handling GIF animations
* Features:

  * Attack button
  * Ability system:

    * displays abilities as buttons when selected
    * player chooses which ability to use
  * Immunity handling:

    * if enemy is immune, a normal attack is applied
    * ability is still consumed
* Added:

  * health and mana labels
* Linked enemy encounters to board cells

---

## Integration

* Connected all frames with the game board
* Events (enemy, portal, sanctuary) trigger corresponding UI screens
* Implemented core gameplay requirements from Part I

---

## Limitations

* The Visitor pattern was not implemented due to time constraints

---

## Technologies Used

* Java
* Swing / GUI components
* GIF animations
* Object-Oriented Programming principles

---

## Conclusion

This project demonstrates:

* GUI design and layout management
* Integration of backend logic into a visual interface
* Problem-solving and debugging in UI-based applications

It represents a transition from a console-based game to a fully interactive graphical application.

---

## Notes

* Character images were sourced from Pinterest (used for visual enhancement)
* Focus was placed on functionality and usability rather than advanced graphics

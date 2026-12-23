Markdown
 Assignment 2: Playlist

 1. Overview & Class Diagram
This project implements the core domain model of a music application in Java using encapsulation and plain arrays (no `ArrayList` and no exceptions). `Artist` is immutable with validated metadata and debut-year checks, `Song` stores immutable track info and artist association while tracking plays, likes, duration, and like rate, and `Playlist` manages a bounded ordered collection of songs with duplicate protection, gap-free removal, reordering, playback, and reporting. Shared song references allow the same track to appear across multiple playlists simultaneously.

![Class Diagram](docs/classes.png)

  2. Build, Run & Screenshots
Requires Java 17 or newer. Run from the `assignment2-playlist` root directory:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
Screenshots:

Main output: docs/screenshots/main.png

LabTests output: docs/screenshots/labtests.png

3. Design Notes
getArtist() vs getSongs(): Artist has only private final fields and no setters, so returning the object directly cannot break encapsulation. Song[] is a mutable array, so returning the internal reference would let external code overwrite or null out elements inside Playlist; returning a defensive copy protects the playlist state.

Aggregation (Playlist -> Song): A Song exists independently of any Playlist and can be referenced by multiple playlists at once (as shown by sharing one Song instance across two playlists). Deleting or modifying a playlist does not destroy the song object itself.

Bug & Fix: While wiring up Playlist.remove(int index), shifting elements left without clearing the last used slot (songs[count - 1] = null) would leave a stale reference in the backing array after decrementing count. Setting that freed cell to null before count-- keeps the internal array clean.

4. AI Use
Tool: Gemini.

Used for: clarifying requirements, checking edge cases, and helping with the UML diagram structure.

Code parts: reviewed and tested locally; AI code completion in the IDE is turned off.



# Grundkurs_Java_Kap14
Aufgabe 1
Implementieren Sie die Methode
public static String delimitedString(String s, char start, char end),
die den Teilstring von s zurückgibt, der mit dem Zeichen start beginnt und mit
dem Zeichen end endet.

Aufgabe 2
Die Methoden padStart und padEnd fügen zu einem String am Anfang bzw. Ende
Auffüllzeichen hinzu, bis der String die vorgegebene Länge erreicht hat. Imple-
mentieren Sie die beiden Methoden:
public static String padStart(String str, int length, char pad) und
public static String padEnd(String str, int length, char pad)

Aufgabe 3
Implementieren Sie die Methode
public static String encode(String text) ,
die einen beliebigen Text verschlüsselt, indem zunächst alle Großbuchstaben in
Kleinbuchstaben gewandelt werden und dann jeder Buchstabe durch seine
Positionsnummer im Alphabet ersetzt wird. Umlaute wie ä sowie ß sollen wie ae
bzw. ss behandelt werden. Alle Zeichen, die keine Buchstaben sind, sollen
ignoriert werden.

Aufgabe 4
Schreiben Sie eine Methode, die testet, ob eine Zeichenkette ein Palindrom ist. Ein
Palindrom ist eine Zeichenkette, die vorwärts und rückwärts gelesen dasselbe
ergibt. Groß- und Kleinschreibung, Satzzeichen und Leerzeichen sollen nicht
berücksichtigt werden.
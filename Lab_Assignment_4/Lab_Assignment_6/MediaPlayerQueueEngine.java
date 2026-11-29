import java.util.*;

class Song {
    private String id;
    private String title;
    private String artist;

    public Song(String id, String title, String artist) {
        this.id = id;
        this.title = title;
        this.artist = artist;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Song song = (Song) o;
        return Objects.equals(id, song.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("%s - %s (%s)", title, artist, id);
    }
}

public class MediaPlayerQueueEngine {
    private LinkedList<Song> playbackQueue;
    private LinkedList<Song> recentHistory;
    private ListIterator<Song> cursor;
    private Song currentSong;
    private boolean lastMovedForward;
    private static final int MAX_HISTORY_SIZE = 5;

    public MediaPlayerQueueEngine() {
        this.playbackQueue = new LinkedList<>();
        this.recentHistory = new LinkedList<>();
        this.cursor = playbackQueue.listIterator();
        this.currentSong = null;
        this.lastMovedForward = true;
    }

    private void resetCursorToCurrent() {
        cursor = playbackQueue.listIterator();
        if (currentSong != null) {
            while (cursor.hasNext()) {
                if (cursor.next().equals(currentSong)) {
                    lastMovedForward = true;
                    break;
                }
            }
        }
    }

    private void recordHistory(Song song) {
        if (song == null) return;
        recentHistory.remove(song);
        recentHistory.addFirst(song);
        if (recentHistory.size() > MAX_HISTORY_SIZE) {
            recentHistory.removeLast();
        }
    }

    // Add song to end of queue
    public void addSong(Song song) {
        playbackQueue.addLast(song);
        resetCursorToCurrent();
        System.out.println("Added to queue: " + song);
    }

    // Priority queueing: O(1) insertion at the front
    public void addPrioritySong(Song song) {
        playbackQueue.addFirst(song);
        resetCursorToCurrent();
        System.out.println("Priority added to front: " + song);
    }

    // Fast insertion at arbitrary position using ListIterator
    public void insertSongAt(int position, Song song) {
        if (position < 0 || position > playbackQueue.size()) {
            System.out.println("Invalid position: " + position);
            return;
        }
        ListIterator<Song> it = playbackQueue.listIterator(position);
        it.add(song);
        resetCursorToCurrent();
        System.out.println("Inserted at position " + position + ": " + song);
    }

    // Efficient O(N) duplicate removal using HashSet + Iterator
    public void removeDuplicates() {
        HashSet<Song> seen = new HashSet<>();
        Iterator<Song> it = playbackQueue.iterator();
        int removedCount = 0;

        while (it.hasNext()) {
            Song s = it.next();
            if (!seen.add(s)) {
                it.remove();
                removedCount++;
            }
        }
        resetCursorToCurrent();
        System.out.println("Removed " + removedCount + " duplicate song(s) from playlist.");
    }

    // Bidirectional forward navigation using ListIterator (no index bottlenecks)
    public Song playNext() {
        if (playbackQueue.isEmpty()) {
            System.out.println("Playback queue is empty.");
            return null;
        }
        // Adjust ListIterator direction change quirk
        if (!lastMovedForward && cursor.hasNext()) {
            cursor.next();
        }
        if (cursor.hasNext()) {
            currentSong = cursor.next();
            lastMovedForward = true;
            recordHistory(currentSong);
            System.out.println("Now Playing (Next): " + currentSong);
            return currentSong;
        } else {
            System.out.println("Reached the end of the playback queue.");
            return null;
        }
    }

    // Bidirectional backward navigation using ListIterator (no index bottlenecks)
    public Song playPrevious() {
        if (playbackQueue.isEmpty()) {
            System.out.println("Playback queue is empty.");
            return null;
        }
        // Adjust ListIterator direction change quirk
        if (lastMovedForward && cursor.hasPrevious()) {
            cursor.previous();
        }
        if (cursor.hasPrevious()) {
            currentSong = cursor.previous();
            lastMovedForward = false;
            recordHistory(currentSong);
            System.out.println("Now Playing (Previous): " + currentSong);
            return currentSong;
        } else {
            System.out.println("Already at the beginning of the playback queue.");
            return null;
        }
    }

    public void displayQueue() {
        System.out.println("Current Playlist Queue (" + playbackQueue.size() + " songs):");
        ListIterator<Song> it = playbackQueue.listIterator();
        int idx = 1;
        while (it.hasNext()) {
            Song s = it.next();
            String marker = s.equals(currentSong) ? " <-- [CURRENT]" : "";
            System.out.println("  " + (idx++) + ". " + s + marker);
        }
    }

    public void displayRecentHistory() {
        System.out.println("Recent Playback History (Most recent first): " + recentHistory);
    }

    public static void main(String[] args) {
        MediaPlayerQueueEngine player = new MediaPlayerQueueEngine();

        Song s1 = new Song("S01", "Blinding Lights", "The Weeknd");
        Song s2 = new Song("S02", "Levitating", "Dua Lipa");
        Song s3 = new Song("S03", "Starboy", "The Weeknd");
        Song s4 = new Song("S04", "Shape of You", "Ed Sheeran");

        // Add songs & test priority/arbitrary insertions
        player.addSong(s1);
        player.addSong(s2);
        player.addPrioritySong(s3);          // Added at front
        player.insertSongAt(2, s4);          // Arbitrary position insertion
        player.addSong(s1);                  // Duplicate entry
        player.addSong(s3);                  // Duplicate entry

        System.out.println("\n--- Playlist Before Duplicate Removal ---");
        player.displayQueue();

        System.out.println("\n--- Removing Duplicates ---");
        player.removeDuplicates();
        player.displayQueue();

        System.out.println("\n--- Bidirectional Navigation (ListIterator) ---");
        player.playNext();     // Plays Starboy
        player.playNext();     // Plays Blinding Lights
        player.playNext();     // Plays Shape of You
        player.playPrevious(); // Moves back to Blinding Lights
        player.playPrevious(); // Moves back to Starboy

        System.out.println();
        player.displayQueue();
        player.displayRecentHistory();
    }
}

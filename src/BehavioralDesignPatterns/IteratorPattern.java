package BehavioralDesignPatterns;

import java.util.*;
import java.util.function.Function;
import java.util.function.Supplier;

interface Iterator {
    String next();
    boolean hasNext();
}

class SimplePlaylistIterator implements Iterator{
    public Playlist playlist;
    int index;

    public SimplePlaylistIterator(Playlist playlist) {
        this.playlist = playlist;
        this.index = 0;
    }

    @Override
    public String next() {
        return playlist.songs.get(index++);
    }

    @Override
    public boolean hasNext() {
        return index < playlist.songs.size();
    }
}

class ShufflePlaylistIterator implements Iterator{
    private List<String> shuffledSongs;
    int index;

    public ShufflePlaylistIterator(Playlist playlist) {
        this.shuffledSongs = new ArrayList<>(playlist.songs);
        this.index = 0;
        Collections.shuffle(shuffledSongs);
    }


    @Override
    public String next() {
        return shuffledSongs.get(index++);
    }

    @Override
    public boolean hasNext() {
        return index < shuffledSongs.size();
    }
}

class Playlist {
    List<String> songs;
    public static final Map<String, Function<Playlist, Iterator>> playlistMap = new HashMap<>();

    public Playlist () {
        songs = new ArrayList<>();
    }

    public void addSong(String song) {
        songs.add(song);
    }

    public Iterator getIterator(String iterator) {
        Function<Playlist, Iterator> creator = playlistMap.get(iterator.toLowerCase());
        if (creator == null) {
            throw new IllegalArgumentException("Unknow iterator");
        }
        return creator.apply(this);
    }

    public static void registerIterator(String iterator, Function<Playlist, Iterator> creator) {
        playlistMap.put(iterator.toLowerCase(), creator);
    }
}

public class IteratorPattern {
    public static void main(String[] args) {
        Playlist.registerIterator("shuffleplaylistiterator", ShufflePlaylistIterator::new);
        Playlist.registerIterator("simpleplaylistiterator", SimplePlaylistIterator::new);

        Playlist playlist = new Playlist();
        playlist.addSong("1");
        playlist.addSong("2");
        playlist.addSong("3");
        playlist.addSong("4");
        playlist.addSong("5");

        Iterator simpleIterator = playlist.getIterator("simpleplaylistiterator");
        System.out.println("Simple Iterator");
        while (simpleIterator.hasNext()) {
            System.out.print(simpleIterator.next() + " ");
        }

        Iterator shuffleIterator = playlist.getIterator("shuffleplaylistiterator");
        System.out.println("\nShuffle Iterator");
        while (shuffleIterator.hasNext()) {
            System.out.print(shuffleIterator.next() + " ");
        }
    }
}

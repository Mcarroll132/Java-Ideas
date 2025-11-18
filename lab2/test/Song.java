package com.lab2.test;

public class Song {

	private String SongTitle;
	private String Artist;
	private int DurationSeconds;
	
	public Song(String songTitle, String artist, int durationSeconds) {
		setSongTitle(songTitle);
		setArtist(artist);
		setDurationSeconds(durationSeconds);
	}

	
	public String getSongTitle() {
		return SongTitle;
	}
	public void setSongTitle(String songTitle) {
		SongTitle = songTitle;
	}
	public String getArtist() {
		return Artist;
	}
	public void setArtist(String artist) {
		Artist = artist;
	}
	public int getDurationSeconds() {
		return DurationSeconds;
	}
	public void setDurationSeconds(int durationSeconds) {
		if (durationSeconds >= 6 && durationSeconds  <= 60) {
			this.DurationSeconds = durationSeconds; }
		else {
				System.out.println("song is invalid range");
		}
	}
	

	
	public String toString() {
		return	"The song is " + getSongTitle() + " by " + getArtist() + ", the song is " + getDurationSeconds() + " seconds long ";
		
		}
	public void PlaySample() {
		if (Artist.equalsIgnoreCase("Coldplay")) {
			System.out.println("Playing Coldplay sample ....... ");
		} else if (Artist.equalsIgnoreCase("Queen")) {
			System.out.println("playing Queen sample.......");
		} else {
			System.out.println("Playing generic music sample .....");
		}
		
	}
	
	
	
}

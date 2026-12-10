package Task9BeanLifeCycle;

public class MusicPlayer 
{
	String songName;
	
	
	public MusicPlayer()
	{
		System.out.println("Music Player Object Created");
	}


	public void setSongName(String songName) 
	{
		this.songName = songName;
	}
	
	public void init()
	{
		System.out.println("Music Player Initialized");
	}
	
	public void playSong()
	{
		System.out.println("Playing Song : "+songName);
	}
	
	public void destroy()
	{
		System.out.println("Music Player Resources Released");
	}

}

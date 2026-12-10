package Task9BeanLifeCycle;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainMusicPlayer 
{
	public static void main(String[] args) 
	{
		ClassPathXmlApplicationContext context =
				new ClassPathXmlApplicationContext("Task9BeanLifeCycle/applicationContext.xml");
		
		MusicPlayer mp = context.getBean("MusicPlayer",MusicPlayer.class);
		mp.playSong();
		context.close();
		
	}

}

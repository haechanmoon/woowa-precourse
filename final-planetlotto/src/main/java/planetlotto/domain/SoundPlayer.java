package planetlotto.domain;

import java.awt.event.*;
import java.io.*;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.*;



public class SoundPlayer extends JFrame implements ActionListener {



    //음악 재생 메서드
    public void Play(String normal)
    {
        try
        {
            AudioInputStream ais = AudioSystem.getAudioInputStream(new File(normal));
            Clip clip = AudioSystem.getClip();
            clip.stop();
            clip.open(ais);
            clip.start();
        }
        catch (Exception ex)
        {
        }
    }


    //생성자
    public SoundPlayer() {

    }


    public void actionPerformed(ActionEvent e) {
        if(e.getActionCommand()=="음악재생버튼"){
            Play("resources/normal.mp3");   //음악재생 메서드 호출. 파라미터로 파일의 위치와 이름을 써줘야 한다.
        }
    }
}
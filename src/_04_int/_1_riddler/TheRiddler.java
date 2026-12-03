package _04_int._1_riddler;

import javax.swing.JOptionPane;

//    Copyright (c) The League of Amazing Programmers 2013-2019
//    Level 0



public class TheRiddler {

	public static void main(String[] args) {

		// 1. Make a variable to hold the score
		int score = 0;
		// 3. Ask the user a riddle. Here are some ideas: bit.ly/some-riddles
		String riddle1 = JOptionPane.showInputDialog("What starts with an E, ends with an E, and contains only one letter");
		// 4. If they got the answer right, pop up "correct!" and increase the score by one
		if(riddle1.equalsIgnoreCase("envelope")) {
			JOptionPane.showMessageDialog(null, "Correct");
			score += 1;
		}
		// 5. Otherwise, say "wrong" and tell them the answer
		else {
			JOptionPane.showMessageDialog(null, "WRONG, the answer is envelope");
		}
		// 6. Add some more riddles
		String riddle2 = JOptionPane.showInputDialog("I am a five-letter word that people eat. Remove my first letter, and I become a form of energy. Remove my first two letters, and I am needed to live. Scramble my last three letters, and you can drink me. What am I?");
		if(riddle2.equalsIgnoreCase("WHEAT")) {
			JOptionPane.showMessageDialog(null, "Correct");
			score += 1;
		}
		else {
			JOptionPane.showMessageDialog(null, "WRONG, the answer is wheat");
		}
		String riddle3 = JOptionPane.showInputDialog("What word is spelled incorrectly in every single dictionary?");
		if(riddle3.equalsIgnoreCase("incorrectly")) {
			JOptionPane.showMessageDialog(null, "Correct");
			score += 1;
		}
		else {
			JOptionPane.showMessageDialog(null, "WRONG, the answer is incorrectly");
		}
		// 2. Make a pop up to show the score.
		JOptionPane.showMessageDialog(null, "Your score is "+score+"/3");
		
		
	}
}


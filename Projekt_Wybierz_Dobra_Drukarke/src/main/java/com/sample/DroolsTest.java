package com.sample;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

public class DroolsTest {

    public static final void main(String[] args) {
        try {
            // load up the knowledge base
	        KieServices ks = KieServices.Factory.get();
    	    KieContainer kContainer = ks.getKieClasspathContainer();
        	KieSession kSession = kContainer.newKieSession("ksession-rules");

            // go !
        	kSession.setGlobal("gui", new DialogGUI());
            kSession.fireAllRules();
            kSession.dispose();
        } catch (Throwable t) {
            t.printStackTrace();
        }
    }

    public static class DialogGUI {
    	
    	public String AskOneChoice(String question, List<String> options) {
    		JPanel panel = new JPanel();
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            panel.add(new JLabel(question));

            ButtonGroup group = new ButtonGroup();
            List<JRadioButton> buttons = new ArrayList<>();

            for (int i = 0; i < options.size(); i++) {
                JRadioButton rb = new JRadioButton(options.get(i));
                if (i == 0) rb.setSelected(true);
                panel.add(rb);
                group.add(rb);
                buttons.add(rb);
            }

            int result = JOptionPane.showConfirmDialog(null, panel, "Choice", 
            		JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);

            if (result == JOptionPane.OK_OPTION) {
                for (JRadioButton rb : buttons)
                    if (rb.isSelected()) return rb.getText();
            }
            return null;
    	}
    	
//    	public List<String> AskMultipleChoice(String question, List<String> options) {
//    		JPanel panel = new JPanel();
//            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
//            panel.add(new JLabel(question));
//
//            List<JCheckBox> boxes = new ArrayList<>();
//            for (String opt : options) {
//                JCheckBox cb = new JCheckBox(opt);
//                panel.add(cb);
//                boxes.add(cb);
//            }
//
//            int result = JOptionPane.showConfirmDialog(null, panel, "Multiple choice", 
//            		JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);
//
//            List<String> selected = new ArrayList<>();
//            if (result == JOptionPane.OK_OPTION) {
//                for (JCheckBox cb : boxes)
//                    if (cb.isSelected()) selected.add(cb.getText());
//            }
//            return selected;
//    	}
    	
    	public void ShowRecommendation(String title, String message) {
    		JOptionPane.showMessageDialog(null, message, title, JOptionPane.INFORMATION_MESSAGE);
    	}
    }

}

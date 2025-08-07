import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class LiveScoreBean {
    private String scoreLine;
    private PropertyChangeSupport support = new PropertyChangeSupport(this);

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }

    public void removePropertyChangeListener(PropertyChangeListener listener) {
        support.removePropertyChangeListener(listener);
    }

    public String getScoreLine() {
        return scoreLine;
    }

    public void setScoreLine(String newScore) {
        String oldScore = this.scoreLine;
        this.scoreLine = newScore;
        support.firePropertyChange("scoreLine", oldScore, newScore);
    }
}

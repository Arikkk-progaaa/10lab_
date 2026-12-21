import java.util.Date;
import java.util.Vector;

public class Project {
	public String _name;
	public Date _start;
	public Date _end;
	public Vector<ResearchAssociate> _unnamed_ResearchAssociate_ = new Vector<ResearchAssociate>();

	public Date getStart() {
		return this._start;
	}

	public void setStart(Date aStart) {
		this._start = aStart;
	}

	public Date getEnd() {
		return this._end;
	}

	public void setEnd(Date aEnd) {
		this._end = aEnd;
	}
}
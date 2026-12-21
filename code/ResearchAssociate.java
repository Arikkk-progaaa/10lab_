import java.util.Vector;

public class ResearchAssociate extends Employee {
	public String _fieldOfStudy;
	public Vector<Institute> _unnamed_Institute_ = new Vector<Institute>();
	public Vector<Project> _unnamed_Project_ = new Vector<Project>();

	public String getFieldOfStudy() {
		return this._fieldOfStudy;
	}

	public void setFieldOfStudy(String aFieldOfStudy) {
		this._fieldOfStudy = aFieldOfStudy;
	}
}
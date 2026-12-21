import java.util.Vector;

public class Faculty {
	public String _name;
	public Employee _dean;
	public Vector<Institute> _unnamed_Institute_ = new Vector<Institute>();

	public String getName() {
		return this._name;
	}

	public void setName(String aName) {
		this._name = aName;
	}

	public void requestToMakeNewCours() {
		throw new UnsupportedOperationException();
	}

	public void acceptRequest() {
		throw new UnsupportedOperationException();
	}

	public void requestToBeLecturer() {
		throw new UnsupportedOperationException();
	}

	public void assignStudentsToCourse() {
		throw new UnsupportedOperationException();
	}

	public void deleteStudentFromCourseList() {
		throw new UnsupportedOperationException();
	}
}
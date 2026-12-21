import java.util.Vector;

public class Course {
	public String _name;
	public int _id;
	public float _hours;
	public Vector<Lecturer> _teaches = new Vector<Lecturer>();

	public String getName() {
		return this._name;
	}

	public void setName(String aName) {
		this._name = aName;
	}

	public int getId() {
		return this._id;
	}

	public void setId(int aId) {
		this._id = aId;
	}

	public float getHours() {
		return this._hours;
	}

	public void setHours(float aHours) {
		this._hours = aHours;
	}

	public void assignStudentToCourse() {
		throw new UnsupportedOperationException();
	}

	public void unsubscribeStudentFromCourse() {
		throw new UnsupportedOperationException();
	}

	public void attendCourse() {
		throw new UnsupportedOperationException();
	}

	public void requestToBeExpelled() {
		throw new UnsupportedOperationException();
	}
}
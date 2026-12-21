public abstract class Employee {
	public int _ssNo;
	public String _name;
	public String _email;
	public int _counter;
	public Faculty _leads;

	public int getSsNo() {
		return this._ssNo;
	}

	public void setSsNo(int aSsNo) {
		this._ssNo = aSsNo;
	}

	public String getName() {
		return this._name;
	}

	public void setName(String aName) {
		this._name = aName;
	}

	public String getEmail() {
		return this._email;
	}

	public void setEmail(String aEmail) {
		this._email = aEmail;
	}

	public int getCounter() {
		return this._counter;
	}

	public void setCounter(int aCounter) {
		this._counter = aCounter;
	}
}
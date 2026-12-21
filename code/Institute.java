import java.util.Vector;

public class Institute {
	public String _name;
	public String _address;
	public Faculty _unnamed_Faculty_;
	public Vector<ResearchAssociate> _unnamed_ResearchAssociate_ = new Vector<ResearchAssociate>();

	public String getName() {
		return this._name;
	}

	public void setName(String aName) {
		this._name = aName;
	}

	public String getAddress() {
		return this._address;
	}

	public void setAddress(String aAddress) {
		this._address = aAddress;
	}
}
package context;

import java.util.HashMap;
import java.util.Map;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class TestContext {

	private RequestSpecification spec;
	private Response response;
    private Map<String,String> testData=new HashMap<>();
    private Map<String,Object> data=new HashMap<>();

    //constructore (pincoContainer cpmatiable )
    public TestContext() {

    }
    //--------- Spec--------
	public RequestSpecification getSpec() {
		return spec;
	}

	//--------ReuestSpec set
		public void  setSpec(RequestSpecification spec) {
			this.spec=spec;

		}

		//------------Response---getresponse
		public Response getResponse() {
			return response;
		}
    //-------set-------Response
		public void setResponse(Response response) {
			this.response=response;
		}


	//----- Dynamic data-------->
// we have to set dynamic value for pathparam
	    public void set(String key, Object value) {
	    	data.put(key, value);
	    }
	 // we have to get dynamic value for pathparam

	    public String getString(String key) {
	        return (String) data.get(key);
	    }

//--------- get whole data
	    public Object get(String key) {
	        return data.get(key);
	    }

	    public void clear() {
	    	testData.clear();
	    }


//-------getdatafromExcel------------
	public Map<String,String> getTestData(){

		return testData;
	}

//-------setDataFromExcelSheet
	public void setTestData(Map<String,String> testData) {

		this.testData=testData;

	}
}

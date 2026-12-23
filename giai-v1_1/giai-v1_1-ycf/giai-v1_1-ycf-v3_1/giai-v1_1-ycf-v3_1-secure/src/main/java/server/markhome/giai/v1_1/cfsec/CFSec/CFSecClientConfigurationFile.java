/*
 *	server.markhome.giai.v1_1.ycf.v3_1.secure.secure - MSS Code Factory 2.13 Fractally Defined Security Interfaces And Implementations
 *	(the "Commercial License") from Mark Stephen Sobkow. You may not use this file nor derive variations
 *	of it except in compliance with the License or Commercial License.
 *
 *
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-Library-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Development-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Deployment-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Distribution-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Transferrable-Ethical-Commercial-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-GPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-LGPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/APACHE-2.0-License.txt
 *
 *	You may obtain a copy of the License at:
 *
 *	    http://gnu.org/
 *
 *	The terms of the Commercial Licenses are tailored to the needs of the client.
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses
 *	is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or
 *	implied.  See the Licenses for the specific language governing permissions and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code,
 *	please contact Mark Stephen Sobkow for a commercial license at mark.sobkow@gmail.com
 *
 *	SPDX-License-Identifier: GPL-3.0
 */

package server.markhome.giai.v1_1.ycf.v3_1.secure.secure;

import java.io.*;
import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.xml.*;

public class CFSecClientConfigurationFile
{
	protected String fileName = null;
	protected Properties props = new Properties();
	protected String keyStore = null;
	protected String deviceName = null;

	public CFSecClientConfigurationFile() {
	}

	public String getFileName() {
		return( fileName );
	}

	public void setFileName( String value ) {
		fileName = value;
	}

	public String get( String theKey ) {
		return( props.getProperty( theKey ) );
	}

	public void set( String theKey, String theValue ) {
		set( theKey, theValue, false );
	}

	public void set(String theKey, String theValue, boolean doSave ) {
		props.put( theKey, theValue );
		if( doSave ) {
			save();
		}
	}

	public void load() {
		load( fileName );
	}

	public void load( String configFileName ) {
		boolean doSave = false;
		try {
			FileReader reader = new FileReader( configFileName );
			props.load( reader );
			reader.close();
			keyStore = null;
			deviceName = null;
			loadServerURLProperties();
		}
		catch( FileNotFoundException e ) {
			doSave = true;
		}
		catch( IOException e ) {
			throw new CFLibRuntimeException( getClass(),
				"load",
				"IOException " + e.getMessage(),
				e );
		}
		if( doSave ) {
			save();
		}
	}

	public void save() {
		try {
			FileWriter writer = new FileWriter( fileName );
			props.store( writer, "CFSecClientConfigurationFile" );
			writer.close();
		}
		catch( IOException e ) {
			throw new CFLibRuntimeException( getClass(),
				"save",
				"IOException " + e.getMessage(),
				e );
		}
	}

	public String getKeyStore() {
		if( keyStore == null ) {
			keyStore = get( "KeyStore" );
		}
		return( keyStore );
	}

	public void setKeyStore( String value ) {
		keyStore = value;
		set( "KeyStore", keyStore );
	}

	public String getDeviceName() {
		if( deviceName == null ) {
			deviceName = get( "DeviceName" );
		}
		return( deviceName );
	}

	public void setDeviceName( String value ) {
		deviceName = value;
		set( "DeviceName", deviceName );
	}

	public final int maxServerURL = 20;
	public final int maxServerURLIndex = maxServerURL - 1;
	public final String attrNamePrefix = "ServerURL";

	protected String arrServerURL[] = new String[0];

	public String[] getServerURLArray() {
		return( arrServerURL );
	}

	public void loadServerURLProperties() {
		int curIdx;
		int maxURL = 0;
		String curURL;
		String attrName;
		for( curIdx = 0; curIdx < maxServerURL; curIdx ++ ) {
			attrName = attrNamePrefix + Integer.toString( curIdx );
			curURL = get( attrName );
			if( ( curURL != null ) && ( curURL.length() > 0 ) ) {
				maxURL = curIdx + 1;
			}
		}
		if( maxURL > 0 ) {
			String newServerURL[] = new String[ maxURL ];
			for( curIdx = 0; curIdx < maxURL; curIdx ++ ) {
				attrName = attrNamePrefix + Integer.toString( curIdx );
				curURL = get( attrName );
				newServerURL[curIdx] = curURL;
			}
			arrServerURL = newServerURL;
		}
	}

	public String getLatestServerURL() {
		String latest;
		String curServerURL[] = arrServerURL;
		if( curServerURL.length > 0 ) {
			latest = curServerURL[0];
		}
		else {
			latest = null;
		}
		return( latest );
	}

	public void setLatestServerURL( String value ) {
		final String S_ProcName = "setLatestServerURL";
		if( ( value == null ) || ( value.length() <= 0 ) ) {
			throw new CFLibNullArgumentException( getClass(),
				S_ProcName,
				1,
				"value" );
		}

		int foundServerURLAtIndex = -1;
		String curServerURLArray[] = arrServerURL;
		int numIdx = curServerURLArray.length;
		int curIdx;
		String curServerURL;

		for( curIdx = 0; curIdx < numIdx; curIdx ++ ) {
			curServerURL = curServerURLArray[curIdx];
			if( value.equals( curServerURL ) ) {
				foundServerURLAtIndex = curIdx;
				curIdx = numIdx;
			}
		}

		if( foundServerURLAtIndex == 0 ) {
			// Do nothing -- it's already at the top
			return;
		}

		String attrName;
		String curValue;
		String newServerURL[];

		if( foundServerURLAtIndex == -1 ) {
			// Not found, needs to be inserted at head
			newServerURL = new String[ numIdx + 1 ];
			newServerURL[0] = value;
			for( curIdx = 0; curIdx < numIdx; curIdx ++ ) {
				newServerURL[ curIdx + 1 ] = arrServerURL[ curIdx ];
			}
			arrServerURL = newServerURL;
			numIdx = newServerURL.length;
			curIdx = numIdx - 1;
			while( curIdx >= 0 ) {
				attrName = attrNamePrefix + Integer.toString( curIdx );
				curValue = newServerURL[ curIdx ];
				set( attrName, curValue );
				curIdx --;
			}
			save();
		}
		else if( foundServerURLAtIndex < maxServerURL ) {
			// Found, needs to move up
			newServerURL = new String[ numIdx ];
			newServerURL[0] = value;
			for( curIdx = 0; curIdx < foundServerURLAtIndex; curIdx ++ ) {
				newServerURL[ curIdx + 1 ] = curServerURLArray[curIdx];
			}
			curIdx ++;
			while( curIdx < numIdx ) {
				newServerURL[ curIdx + 1 ] = curServerURLArray[curIdx];
				curIdx ++;
			}
		}
		else {
			// Found past maximum allowable index, trim array of serverURL.
			newServerURL = new String[ maxServerURL ];
			newServerURL[0] = value;
			for( curIdx = 0; curIdx < maxServerURL; curIdx ++ ) {
				newServerURL[ curIdx + 1 ] = curServerURLArray[curIdx];
			}
		}

		arrServerURL = newServerURL;
		numIdx = newServerURL.length;
		for( curIdx = 0; curIdx < numIdx; curIdx ++ ) {
			attrName = attrNamePrefix + Integer.toString( curIdx );
			curValue = newServerURL[ curIdx ];
			set( attrName, curValue );
		}

		save();
	}
}

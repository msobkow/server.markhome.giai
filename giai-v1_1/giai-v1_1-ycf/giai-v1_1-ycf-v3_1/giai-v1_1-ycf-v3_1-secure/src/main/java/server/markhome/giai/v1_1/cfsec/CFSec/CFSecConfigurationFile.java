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

public class CFSecConfigurationFile
{
	protected String fileName = null;
	protected Properties props = new Properties();

	protected int netServerPort = -1;	protected String dbServerClassName = null;
	protected String dbServer = null;
	protected int dbPort = -1;

	protected String dbDatabase = null;	protected String dbUserName = null;
	protected String dbPassword = null;

	public CFSecConfigurationFile() {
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
			props.store( writer, "CFSecConfigurationFile" );
			writer.close();
		}
		catch( IOException e ) {
			throw new CFLibRuntimeException( getClass(),
				"save",
				"IOException " + e.getMessage(),
				e );
		}
	}

	public int getNetServerPort() {
		if( netServerPort < 0 ) {
			String strValue = get( "NetServerPort" );
			netServerPort = Integer.parseInt( strValue );
		}
		return( netServerPort );
	}

	public void setNetServerPort( int value ) {
		netServerPort = value;
		String strValue = Integer.toString( netServerPort );
		set( "NetServerPort", strValue );
	}

	public String getDbServerClassName() {
		if( dbServerClassName == null ) {
			dbServerClassName = get( "DbServerClassName" );
		}
		return( dbServerClassName );
	}

	public void setDbServerClassName( String value ) {
		dbServerClassName = value;
		set( "DbServerClassName", dbServerClassName );
	}

	public String getDbServer() {
		if( dbServer == null ) {
			dbServer = get( "DbServer" );
		}
		return( dbServer );
	}

	public void setDbServer( String value ) {
		dbServer = value;
		set( "DbServer", dbServer );
	}

	public int getDbPort() {
		if( dbPort < 0 ) {
			String strValue = get( "DbPort" );
			dbPort = Integer.parseInt( strValue );
		}
		return( dbPort );
	}

	public void setDbPort( int value ) {
		dbPort = value;
		String strValue = Integer.toString( dbPort );
		set( "DbPort", strValue );
	}

	public String getDbDatabase() {
		if( dbDatabase == null ) {
			dbDatabase = get( "DbDatabase" );
		}
		return( dbDatabase );
	}

	public void setDbDatabase( String value ) {
		dbDatabase = value;
		set( "DbDatabase", dbDatabase );
	}

	public String getDbUserName() {
		if( dbUserName == null ) {
			dbUserName = get( "DbUserName" );
		}
		return( dbUserName );
	}

	public void setDbUserName( String value ) {
		dbUserName = value;
		set( "DbUserName", dbUserName );
	}

	public String getDbPassword() {
		if( dbPassword == null ) {
			dbPassword = get( "DbPassword" );
		}
		return( dbPassword );
	}

	public void setDbPassword( String value ) {
		dbPassword = value;
		set( "DbPassword", dbPassword );
	}

}

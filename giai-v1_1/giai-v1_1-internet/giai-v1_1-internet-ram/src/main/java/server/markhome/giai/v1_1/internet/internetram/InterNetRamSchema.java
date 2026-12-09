// Description: Java 25 implementation of an in-memory RAM InterNet schema.

/*
 *	com.tournamenthouse.mms.MovMemSys
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Tournamenthouse International Movement Memory System (MMS) 1.1
 *	
 *	This file and related directories are part of The Tournamenthouse International
 *	Movement Memory System, Version 1.1.
 *	
 *	This file and related directories consist of proprietary software copyright
 *	and owned by Robert Pomedli of Tournamenthouse.com headquartered in Orleans,
 *	Ontario, Canada, and produced in accordance with Canadian Legal requirements.
 *	
 *	All rights reserved. You may not possess, review, reference, or use this
 *	file or the subdirectories below unless authorized in writing by Robert Pomedli.
 *	
 *	Unless required by applicable law or agreed to in writing, software
 *	distributed under the License is distributed on an "AS IS" BASIS,
 *	WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied,
 *	unless required by the Canadian Legal System or international Treaties that
 *	Canada has signed on to.
 *	
 *	See the License for the specific language governing permissions and
 *	limitations under the License.
 *	
 *	This project incorporates and requires the giai-core 1.1 services from Mark
 *	Stephen Sobkow's projects:
 *	
 *		git clone git://github.com/msobkow/server.markhome.giai.giai-core.git
 *	
 *	Tournamenthouse International and Robert Pomedli are granted a Commercial Distribution
 *	License for giai-core by Mark Stephen Sobkow effective 2026-12-01T00:00:00Z as described
 *	by the sample license included with this project source, allowing them to distribute
 *	modified versions of the giai-core source code if they so require.
 *	
 */

package server.markhome.giai.v1_1.internet.internetram;

import java.lang.reflect.*;
import java.net.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.secure.secureobj.*;
import server.markhome.giai.v1_1.internet.internetobj.*;
import server.markhome.giai.v1_1.secure.secure.buff.*;
import server.markhome.giai.v1_1.internet.internet.buff.*;
import server.markhome.giai.v1_1.internet.internetsaxloader.*;

import server.markhome.giai.v1_1.secure.secure.buff.SecureBuffSchema;
import server.markhome.giai.v1_1.secure.secure.buff.SecureBuffFactoryService;
import server.markhome.giai.v1_1.internet.internet.buff.InterNetBuffSchema;
import server.markhome.giai.v1_1.internet.internet.buff.InterNetBuffFactoryService;
//import server.markhome.giai.v1_1.internet.internetpub.buff.InterNetPubBuffFactoryService;

public class InterNetRamSchema
	extends InterNetBuffSchema
	implements IInterNetSchema
{
	protected int nextMimeTypeIdGenValue = 1;
	protected int nextURLProtocolIdGenValue = 1;


	public InterNetRamSchema() {
		super();
		tableLicense = new InterNetRamLicenseTable( this );
		tableMajorVersion = new InterNetRamMajorVersionTable( this );
		tableMimeType = new InterNetRamMimeTypeTable( this );
		tableMinorVersion = new InterNetRamMinorVersionTable( this );
		tableSubProject = new InterNetRamSubProjectTable( this );
		tableTld = new InterNetRamTldTable( this );
		tableTopDomain = new InterNetRamTopDomainTable( this );
		tableTopProject = new InterNetRamTopProjectTable( this );
		tableURLProtocol = new InterNetRamURLProtocolTable( this );
	}

	@Override
	public IInterNetSchema newSchema() {
		throw new CFMustOverrideException( getClass(), "newSchema" );
	}

	@Override
	public int nextMimeTypeIdGen() {
		int next = nextMimeTypeIdGenValue++;
		return( next );
	}

	@Override
	public int nextURLProtocolIdGen() {
		int next = nextURLProtocolIdGenValue++;
		return( next );
	}

	@Override
	public CFDbKeyHash384 nextMajorVersionIdGen() {
		CFDbKeyHash384 retval = new CFDbKeyHash384(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash384 nextMinorVersionIdGen() {
		CFDbKeyHash384 retval = new CFDbKeyHash384(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash384 nextSubProjectIdGen() {
		CFDbKeyHash384 retval = new CFDbKeyHash384(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash384 nextTldIdGen() {
		CFDbKeyHash384 retval = new CFDbKeyHash384(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash384 nextTopDomainIdGen() {
		CFDbKeyHash384 retval = new CFDbKeyHash384(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash384 nextTopProjectIdGen() {
		CFDbKeyHash384 retval = new CFDbKeyHash384(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash384 nextLicenseIdGen() {
		CFDbKeyHash384 retval = new CFDbKeyHash384(0);
		return( retval );
	}

	public String fileImport( SecureAuthorization Authorization,
		String fileName,
		String fileContent )
	{
		final String S_ProcName = "fileImport";
		if( ( fileName == null ) || ( fileName.length() <= 0 ) ) {
			throw new CFNullArgumentException( getClass(),
				S_ProcName,
				1,
				"fileName" );
		}
		if( ( fileContent == null ) || ( fileContent.length() <= 0 ) ) {
			throw new CFNullArgumentException( getClass(),
				S_ProcName,
				2,
				"fileContent" );
		}

		InterNetSaxLoader saxLoader = new InterNetSaxLoader();
		IInterNetSchemaObj schemaObj = new InterNetSchemaObj();
		schemaObj.setInterNetBackingStore( this );
		saxLoader.setSchemaObj( schemaObj );
		ISecureClusterObj useCluster = schemaObj.getClusterTableObj().readClusterByIdIdx( Authorization.getSecClusterId() );
		ISecureTenantObj useTenant = schemaObj.getTenantTableObj().readTenantByIdIdx( Authorization.getSecTenantId() );
		CFCachedMessageLog runlog = new CFCachedMessageLog();
		saxLoader.setLog( runlog );
		saxLoader.setUseCluster( useCluster );
		saxLoader.setUseTenant( useTenant );
		saxLoader.parseStringContents( fileContent );
		String logFileContent = runlog.getCacheContents();
		if( logFileContent == null ) {
			logFileContent = "";
		}

		return( logFileContent );
	}

		
	@Override
	public void wireTableTableInstances() {
		if (tableLicense == null || !(tableLicense instanceof InterNetRamLicenseTable)) {
			tableLicense = new InterNetRamLicenseTable(this);
		}
		if (tableMajorVersion == null || !(tableMajorVersion instanceof InterNetRamMajorVersionTable)) {
			tableMajorVersion = new InterNetRamMajorVersionTable(this);
		}
		if (tableMimeType == null || !(tableMimeType instanceof InterNetRamMimeTypeTable)) {
			tableMimeType = new InterNetRamMimeTypeTable(this);
		}
		if (tableMinorVersion == null || !(tableMinorVersion instanceof InterNetRamMinorVersionTable)) {
			tableMinorVersion = new InterNetRamMinorVersionTable(this);
		}
		if (tableSubProject == null || !(tableSubProject instanceof InterNetRamSubProjectTable)) {
			tableSubProject = new InterNetRamSubProjectTable(this);
		}
		if (tableTld == null || !(tableTld instanceof InterNetRamTldTable)) {
			tableTld = new InterNetRamTldTable(this);
		}
		if (tableTopDomain == null || !(tableTopDomain instanceof InterNetRamTopDomainTable)) {
			tableTopDomain = new InterNetRamTopDomainTable(this);
		}
		if (tableTopProject == null || !(tableTopProject instanceof InterNetRamTopProjectTable)) {
			tableTopProject = new InterNetRamTopProjectTable(this);
		}
		if (tableURLProtocol == null || !(tableURLProtocol instanceof InterNetRamURLProtocolTable)) {
			tableURLProtocol = new InterNetRamURLProtocolTable(this);
		}
	}
}

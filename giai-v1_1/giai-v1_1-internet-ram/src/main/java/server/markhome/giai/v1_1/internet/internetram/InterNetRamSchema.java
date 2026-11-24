// Description: Java 25 implementation of an in-memory RAM InterNet schema.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	
 *	Copyright 2016-2027 Mark Stephen Sobkow
 *	
 *	This file is part of the Yorkton Code Fractal Business Model.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model
 *	is available under dual commercial license from Mark Stephen Sobkow, or under the terms
 *	of the GNU General Public License, Version 3 or later with classpath exception.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	free software: you can redistribute it and/or modify it under the terms of the GNU General
 *	Public License as published by the Free Software Foundation, either version 3 of the License, or
 *	(at your option) any later version.
 *	
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model is
 *	distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even
 *	the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or
 *	implied unless required by Canadian Software Standards or International Law and Treaties.
 *	
 *	You should have received a copy of the GNU General Public License along with
 *	Guided Intelligence Architecture Implementation BusModel - Business Application Model.
 *	If not, see https://www.gnu.org/licenses/.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate
 *	it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mark.sobkow@gmail.com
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
	public CFDbKeyHash256 nextMajorVersionIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextMinorVersionIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextSubProjectIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextTldIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextTopDomainIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextTopProjectIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
		return( retval );
	}

	@Override
	public CFDbKeyHash256 nextLicenseIdGen() {
		CFDbKeyHash256 retval = new CFDbKeyHash256(0);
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

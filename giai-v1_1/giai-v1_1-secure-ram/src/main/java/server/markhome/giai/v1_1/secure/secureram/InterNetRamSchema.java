// Description: Java 25 implementation of an in-memory RAM InterNet schema.

/*
 *	server.markhome.giai.InterNet
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	Guided Intelligence Architecture Implementation Internet Essentials
 *	
 *	This file is part of Guided Intelligence Architecture Implementation.
 *	
 *	Licensed under the Apache License, Version 2.0 (the "License"); you may not use this
 *	file except in compliance with the License.  You may obtain a copy of the License at
 *	
 *	http://www.apache.org/licenses/LICENSE-2.0
 *	
 *	Guided Intelligence Architecture Implementation InterNet Essentials is distributed in
 *	the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied
 *	warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE express or implied unless
 *	required by Canadian Software Standards or International Law or Treaties.
 *	
 */

package server.markhome.giai.v1_1.secure.secureram;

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
import server.markhome.giai.v1_1.secure.internetsaxloader.*;

import server.markhome.giai.v1_1.secure.secure.buff.SecureBuffSchema;
import server.markhome.giai.v1_1.secure.secure.buff.SecureBuffFactoryService;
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

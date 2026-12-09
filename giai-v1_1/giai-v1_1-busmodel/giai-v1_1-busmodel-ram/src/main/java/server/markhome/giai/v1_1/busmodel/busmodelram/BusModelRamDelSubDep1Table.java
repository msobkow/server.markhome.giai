
// Description: Java 25 in-memory RAM DbIO implementation for DelSubDep1.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.busmodel.busmodelram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.secure.secure.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.fractal.gikb.*;
import server.markhome.giai.v1_1.busmodel.busmodel.*;
import server.markhome.giai.v1_1.secure.secure.buff.*;
import server.markhome.giai.v1_1.internet.internet.buff.*;
import server.markhome.giai.v1_1.fractal.gikb.buff.*;
import server.markhome.giai.v1_1.busmodel.busmodel.buff.*;
import server.markhome.giai.v1_1.secure.secureobj.*;
import server.markhome.giai.v1_1.internet.internetobj.*;
import server.markhome.giai.v1_1.fractal.gikbobj.*;
import server.markhome.giai.v1_1.busmodel.busmodelobj.*;

/*
 *	BusModelRamDelSubDep1Table in-memory RAM DbIO implementation
 *	for DelSubDep1.
 */
public class BusModelRamDelSubDep1Table
	implements IBusModelDelSubDep1Table
{
	private IBusModelSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				BusModelBuffDelSubDep1 > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				BusModelBuffDelSubDep1 >();
	private Map< BusModelBuffDelSubDep1ByDelTopDepIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffDelSubDep1 >> dictByDelTopDepIdx
		= new HashMap< BusModelBuffDelSubDep1ByDelTopDepIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffDelSubDep1 >>();
	private Map< BusModelBuffDelSubDep1ByUNameIdxKey,
			BusModelBuffDelSubDep1 > dictByUNameIdx
		= new HashMap< BusModelBuffDelSubDep1ByUNameIdxKey,
			BusModelBuffDelSubDep1 >();

	public BusModelRamDelSubDep1Table( IBusModelSchema argSchema ) {
		schema = argSchema;
	}

	public BusModelBuffScope ensureRec(IBusModelScope rec) {
		if (rec == null) {
			return( null );
		}
		else {
			return (((BusModelBuffScopeFactoryService)(schema.getBusModelBuffFactory().getFactoryScope())).ensureRec(rec));
		}
	}

	@Override
	public IBusModelDelSubDep1 createDelSubDep1( ISecureAuthorization Authorization,
		IBusModelDelSubDep1 iBuff )
	{
		final String S_ProcName = "createDelSubDep1";
		
		BusModelBuffDelSubDep1 Buff = (BusModelBuffDelSubDep1)(schema.getTableDelDep().createDelDep( Authorization,
			iBuff ));
		$implCommaIJavaOptAtomType$ pkey;
		pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		BusModelBuffDelSubDep1ByDelTopDepIdxKey keyDelTopDepIdx = (BusModelBuffDelSubDep1ByDelTopDepIdxKey)schema.getBusModelBuffFactory().getFactoryDelSubDep1().newByDelTopDepIdxKey();
		keyDelTopDepIdx.setRequiredDelTopDepId( Buff.getRequiredDelTopDepId() );

		BusModelBuffDelSubDep1ByUNameIdxKey keyUNameIdx = (BusModelBuffDelSubDep1ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryDelSubDep1().newByUNameIdxKey();
		keyUNameIdx.setRequiredDelTopDepId( Buff.getRequiredDelTopDepId() );
		keyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUNameIdx.containsKey( keyUNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"DelSubDep1UNameIdx",
				"DelSubDep1UNameIdx",
				keyUNameIdx );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableDelDep().readDerivedByIdIdx( Authorization,
						Buff.getRequiredId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"DelDep",
						"DelDep",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableDelTopDep().readDerivedByIdIdx( Authorization,
						Buff.getRequiredDelTopDepId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"DelTopDep",
						"DelTopDep",
						"DelTopDep",
						"DelTopDep",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, BusModelBuffDelSubDep1 > subdictDelTopDepIdx;
		if( dictByDelTopDepIdx.containsKey( keyDelTopDepIdx ) ) {
			subdictDelTopDepIdx = dictByDelTopDepIdx.get( keyDelTopDepIdx );
		}
		else {
			subdictDelTopDepIdx = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffDelSubDep1 >();
			dictByDelTopDepIdx.put( keyDelTopDepIdx, subdictDelTopDepIdx );
		}
		subdictDelTopDepIdx.put( pkey, Buff );

		dictByUNameIdx.put( keyUNameIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IBusModelDelSubDep1.CLASS_CODE) {
				BusModelBuffDelSubDep1 retbuff = ((BusModelBuffDelSubDep1)(schema.getBusModelBuffFactory().getFactoryDelSubDep1().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IBusModelDelSubDep1 readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamDelSubDep1.readDerived";
		IBusModelDelSubDep1 buff;
		if( PKey == null ) {
			return( null );
		}
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelDelSubDep1 lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamDelSubDep1.lockDerived";
		IBusModelDelSubDep1 buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelDelSubDep1[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "BusModelRamDelSubDep1.readAllDerived";
		IBusModelDelSubDep1[] retList = new IBusModelDelSubDep1[ dictByPKey.values().size() ];
		Iterator< BusModelBuffDelSubDep1 > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IBusModelDelSubDep1[] readDerivedByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TenantId )
	{
		final String S_ProcName = "BusModelRamScope.readDerivedByTenantIdx";
		IBusModelScope buffList[] = schema.getTableScope().readDerivedByTenantIdx( Authorization,
			TenantId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IBusModelScope buff;
			ArrayList<IBusModelDelSubDep1> filteredList = new ArrayList<IBusModelDelSubDep1>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelDelSubDep1 ) ) {
					filteredList.add( (IBusModelDelSubDep1)buff );
				}
			}
			return( filteredList.toArray( new IBusModelDelSubDep1[0] ) );
		}
	}

	@Override
	public IBusModelDelSubDep1[] readDerivedByDefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 DefSchemaId )
	{
		final String S_ProcName = "BusModelRamDelDep.readDerivedByDefSchemaIdx";
		IBusModelDelDep buffList[] = schema.getTableDelDep().readDerivedByDefSchemaIdx( Authorization,
			DefSchemaId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IBusModelDelDep buff;
			ArrayList<IBusModelDelSubDep1> filteredList = new ArrayList<IBusModelDelSubDep1>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelDelSubDep1 ) ) {
					filteredList.add( (IBusModelDelSubDep1)buff );
				}
			}
			return( filteredList.toArray( new IBusModelDelSubDep1[0] ) );
		}
	}

	@Override
	public IBusModelDelSubDep1[] readDerivedByDelDepIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 RelationId )
	{
		final String S_ProcName = "BusModelRamDelDep.readDerivedByDelDepIdx";
		IBusModelDelDep buffList[] = schema.getTableDelDep().readDerivedByDelDepIdx( Authorization,
			RelationId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IBusModelDelDep buff;
			ArrayList<IBusModelDelSubDep1> filteredList = new ArrayList<IBusModelDelSubDep1>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelDelSubDep1 ) ) {
					filteredList.add( (IBusModelDelSubDep1)buff );
				}
			}
			return( filteredList.toArray( new IBusModelDelSubDep1[0] ) );
		}
	}

	@Override
	public IBusModelDelSubDep1[] readDerivedByDelTopDepIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 DelTopDepId )
	{
		final String S_ProcName = "BusModelRamDelSubDep1.readDerivedByDelTopDepIdx";
		BusModelBuffDelSubDep1ByDelTopDepIdxKey key = (BusModelBuffDelSubDep1ByDelTopDepIdxKey)schema.getBusModelBuffFactory().getFactoryDelSubDep1().newByDelTopDepIdxKey();

		key.setRequiredDelTopDepId( DelTopDepId );
		IBusModelDelSubDep1[] recArray;
		if( dictByDelTopDepIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffDelSubDep1 > subdictDelTopDepIdx
				= dictByDelTopDepIdx.get( key );
			recArray = new IBusModelDelSubDep1[ subdictDelTopDepIdx.size() ];
			Iterator< BusModelBuffDelSubDep1 > iter = subdictDelTopDepIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffDelSubDep1 > subdictDelTopDepIdx
				= new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffDelSubDep1 >();
			dictByDelTopDepIdx.put( key, subdictDelTopDepIdx );
			recArray = new IBusModelDelSubDep1[0];
		}
		return( recArray );
	}

	@Override
	public IBusModelDelSubDep1 readDerivedByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 DelTopDepId,
		String Name )
	{
		final String S_ProcName = "BusModelRamDelSubDep1.readDerivedByUNameIdx";
		BusModelBuffDelSubDep1ByUNameIdxKey key = (BusModelBuffDelSubDep1ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryDelSubDep1().newByUNameIdxKey();

		key.setRequiredDelTopDepId( DelTopDepId );
		key.setRequiredName( Name );
		IBusModelDelSubDep1 buff;
		if( dictByUNameIdx.containsKey( key ) ) {
			buff = dictByUNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelDelSubDep1 readDerivedByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "BusModelRamScope.readDerivedByIdIdx() ";
		IBusModelDelSubDep1 buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelDelSubDep1 readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamDelSubDep1.readRec";
		IBusModelDelSubDep1 buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IBusModelDelSubDep1.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelDelSubDep1 lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IBusModelDelSubDep1 buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IBusModelDelSubDep1.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelDelSubDep1[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "BusModelRamDelSubDep1.readAllRec";
		IBusModelDelSubDep1 buff;
		ArrayList<IBusModelDelSubDep1> filteredList = new ArrayList<IBusModelDelSubDep1>();
		IBusModelDelSubDep1[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelDelSubDep1.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IBusModelDelSubDep1[0] ) );
	}

	@Override
	public IBusModelDelSubDep1 readRecByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "BusModelRamScope.readRecByIdIdx() ";
		IBusModelDelSubDep1 buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == IBusModelScope.CLASS_CODE ) ) {
			return( (IBusModelDelSubDep1)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IBusModelDelSubDep1[] readRecByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TenantId )
	{
		final String S_ProcName = "BusModelRamScope.readRecByTenantIdx() ";
		IBusModelDelSubDep1 buff;
		ArrayList<IBusModelDelSubDep1> filteredList = new ArrayList<IBusModelDelSubDep1>();
		IBusModelDelSubDep1[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelScope.CLASS_CODE ) ) {
				filteredList.add( (IBusModelDelSubDep1)buff );
			}
		}
		return( filteredList.toArray( new IBusModelDelSubDep1[0] ) );
	}

	@Override
	public IBusModelDelSubDep1[] readRecByDefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 DefSchemaId )
	{
		final String S_ProcName = "BusModelRamDelDep.readRecByDefSchemaIdx() ";
		IBusModelDelSubDep1 buff;
		ArrayList<IBusModelDelSubDep1> filteredList = new ArrayList<IBusModelDelSubDep1>();
		IBusModelDelSubDep1[] buffList = readDerivedByDefSchemaIdx( Authorization,
			DefSchemaId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelDelDep.CLASS_CODE ) ) {
				filteredList.add( (IBusModelDelSubDep1)buff );
			}
		}
		return( filteredList.toArray( new IBusModelDelSubDep1[0] ) );
	}

	@Override
	public IBusModelDelSubDep1[] readRecByDelDepIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 RelationId )
	{
		final String S_ProcName = "BusModelRamDelDep.readRecByDelDepIdx() ";
		IBusModelDelSubDep1 buff;
		ArrayList<IBusModelDelSubDep1> filteredList = new ArrayList<IBusModelDelSubDep1>();
		IBusModelDelSubDep1[] buffList = readDerivedByDelDepIdx( Authorization,
			RelationId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelDelDep.CLASS_CODE ) ) {
				filteredList.add( (IBusModelDelSubDep1)buff );
			}
		}
		return( filteredList.toArray( new IBusModelDelSubDep1[0] ) );
	}

	@Override
	public IBusModelDelSubDep1[] readRecByDelTopDepIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 DelTopDepId )
	{
		final String S_ProcName = "BusModelRamDelSubDep1.readRecByDelTopDepIdx() ";
		IBusModelDelSubDep1 buff;
		ArrayList<IBusModelDelSubDep1> filteredList = new ArrayList<IBusModelDelSubDep1>();
		IBusModelDelSubDep1[] buffList = readDerivedByDelTopDepIdx( Authorization,
			DelTopDepId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelDelSubDep1.CLASS_CODE ) ) {
				filteredList.add( (IBusModelDelSubDep1)buff );
			}
		}
		return( filteredList.toArray( new IBusModelDelSubDep1[0] ) );
	}

	@Override
	public IBusModelDelSubDep1 readRecByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 DelTopDepId,
		String Name )
	{
		final String S_ProcName = "BusModelRamDelSubDep1.readRecByUNameIdx() ";
		IBusModelDelSubDep1 buff = readDerivedByUNameIdx( Authorization,
			DelTopDepId,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IBusModelDelSubDep1.CLASS_CODE ) ) {
			return( (IBusModelDelSubDep1)buff );
		}
		else {
			return( null );
		}
	}

	public IBusModelDelSubDep1 updateDelSubDep1( ISecureAuthorization Authorization,
		IBusModelDelSubDep1 iBuff )
	{
		BusModelBuffDelSubDep1 Buff = (BusModelBuffDelSubDep1)(schema.getTableDelDep().updateDelDep( Authorization,	iBuff ));
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		BusModelBuffDelSubDep1 existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateDelSubDep1",
				"Existing record not found",
				"Existing record not found",
				"DelSubDep1",
				"DelSubDep1",
				pkey );
		}
		BusModelBuffDelSubDep1ByDelTopDepIdxKey existingKeyDelTopDepIdx = (BusModelBuffDelSubDep1ByDelTopDepIdxKey)schema.getBusModelBuffFactory().getFactoryDelSubDep1().newByDelTopDepIdxKey();
		existingKeyDelTopDepIdx.setRequiredDelTopDepId( existing.getRequiredDelTopDepId() );

		BusModelBuffDelSubDep1ByDelTopDepIdxKey newKeyDelTopDepIdx = (BusModelBuffDelSubDep1ByDelTopDepIdxKey)schema.getBusModelBuffFactory().getFactoryDelSubDep1().newByDelTopDepIdxKey();
		newKeyDelTopDepIdx.setRequiredDelTopDepId( Buff.getRequiredDelTopDepId() );

		BusModelBuffDelSubDep1ByUNameIdxKey existingKeyUNameIdx = (BusModelBuffDelSubDep1ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryDelSubDep1().newByUNameIdxKey();
		existingKeyUNameIdx.setRequiredDelTopDepId( existing.getRequiredDelTopDepId() );
		existingKeyUNameIdx.setRequiredName( existing.getRequiredName() );

		BusModelBuffDelSubDep1ByUNameIdxKey newKeyUNameIdx = (BusModelBuffDelSubDep1ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryDelSubDep1().newByUNameIdxKey();
		newKeyUNameIdx.setRequiredDelTopDepId( Buff.getRequiredDelTopDepId() );
		newKeyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyUNameIdx.equals( newKeyUNameIdx ) ) {
			if( dictByUNameIdx.containsKey( newKeyUNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateDelSubDep1",
					"DelSubDep1UNameIdx",
					"DelSubDep1UNameIdx",
					newKeyUNameIdx );
			}
		}

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableDelDep().readDerivedByIdIdx( Authorization,
						Buff.getRequiredId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateDelSubDep1",
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"DelDep",
						"DelDep",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableDelTopDep().readDerivedByIdIdx( Authorization,
						Buff.getRequiredDelTopDepId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateDelSubDep1",
						"Container",
						"Container",
						"DelTopDep",
						"DelTopDep",
						"DelTopDep",
						"DelTopDep",
						null );
				}
			}
		}

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, BusModelBuffDelSubDep1 > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByDelTopDepIdx.get( existingKeyDelTopDepIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByDelTopDepIdx.containsKey( newKeyDelTopDepIdx ) ) {
			subdict = dictByDelTopDepIdx.get( newKeyDelTopDepIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffDelSubDep1 >();
			dictByDelTopDepIdx.put( newKeyDelTopDepIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByUNameIdx.remove( existingKeyUNameIdx );
		dictByUNameIdx.put( newKeyUNameIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteDelSubDep1( ISecureAuthorization Authorization,
		IBusModelDelSubDep1 iBuff )
	{
		final String S_ProcName = "BusModelRamDelSubDep1Table.deleteDelSubDep1() ";
		BusModelBuffDelSubDep1 Buff = (BusModelBuffDelSubDep1)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		BusModelBuffDelSubDep1 existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteDelSubDep1",
				pkey );
		}
		// Short circuit self-referential code to prevent stack overflows
		Object arrCheckDelDep[] = schema.getTableDelSubDep2().readDerivedByContDelDep1Idx( Authorization,
						existing.getRequiredId() );
		if( arrCheckDelDep.length > 0 ) {
			schema.getTableDelSubDep2().deleteDelSubDep2ByContDelDep1Idx( Authorization,
						existing.getRequiredId() );
		}
		BusModelBuffDelSubDep1ByDelTopDepIdxKey keyDelTopDepIdx = (BusModelBuffDelSubDep1ByDelTopDepIdxKey)schema.getBusModelBuffFactory().getFactoryDelSubDep1().newByDelTopDepIdxKey();
		keyDelTopDepIdx.setRequiredDelTopDepId( existing.getRequiredDelTopDepId() );

		BusModelBuffDelSubDep1ByUNameIdxKey keyUNameIdx = (BusModelBuffDelSubDep1ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryDelSubDep1().newByUNameIdxKey();
		keyUNameIdx.setRequiredDelTopDepId( existing.getRequiredDelTopDepId() );
		keyUNameIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, BusModelBuffDelSubDep1 > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByDelTopDepIdx.get( keyDelTopDepIdx );
		subdict.remove( pkey );

		dictByUNameIdx.remove( keyUNameIdx );

		schema.getTableDelDep().deleteDelDep( Authorization,
			Buff );
	}
	@Override
	public void deleteDelSubDep1ByDelTopDepIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argDelTopDepId )
	{
		BusModelBuffDelSubDep1ByDelTopDepIdxKey key = (BusModelBuffDelSubDep1ByDelTopDepIdxKey)schema.getBusModelBuffFactory().getFactoryDelSubDep1().newByDelTopDepIdxKey();
		key.setRequiredDelTopDepId( argDelTopDepId );
		deleteDelSubDep1ByDelTopDepIdx( Authorization, key );
	}

	@Override
	public void deleteDelSubDep1ByDelTopDepIdx( ISecureAuthorization Authorization,
		IBusModelDelSubDep1ByDelTopDepIdxKey argKey )
	{
		BusModelBuffDelSubDep1 cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffDelSubDep1> matchSet = new LinkedList<BusModelBuffDelSubDep1>();
		Iterator<BusModelBuffDelSubDep1> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffDelSubDep1> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffDelSubDep1)(schema.getTableDelSubDep1().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteDelSubDep1( Authorization, cur );
		}
	}

	@Override
	public void deleteDelSubDep1ByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argDelTopDepId,
		String argName )
	{
		BusModelBuffDelSubDep1ByUNameIdxKey key = (BusModelBuffDelSubDep1ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryDelSubDep1().newByUNameIdxKey();
		key.setRequiredDelTopDepId( argDelTopDepId );
		key.setRequiredName( argName );
		deleteDelSubDep1ByUNameIdx( Authorization, key );
	}

	@Override
	public void deleteDelSubDep1ByUNameIdx( ISecureAuthorization Authorization,
		IBusModelDelSubDep1ByUNameIdxKey argKey )
	{
		BusModelBuffDelSubDep1 cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffDelSubDep1> matchSet = new LinkedList<BusModelBuffDelSubDep1>();
		Iterator<BusModelBuffDelSubDep1> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffDelSubDep1> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffDelSubDep1)(schema.getTableDelSubDep1().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteDelSubDep1( Authorization, cur );
		}
	}

	@Override
	public void deleteDelSubDep1ByDefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argDefSchemaId )
	{
		BusModelBuffDelDepByDefSchemaIdxKey key = (BusModelBuffDelDepByDefSchemaIdxKey)schema.getBusModelBuffFactory().getFactoryDelDep().newByDefSchemaIdxKey();
		key.setOptionalDefSchemaId( argDefSchemaId );
		deleteDelSubDep1ByDefSchemaIdx( Authorization, key );
	}

	@Override
	public void deleteDelSubDep1ByDefSchemaIdx( ISecureAuthorization Authorization,
		IBusModelDelDepByDefSchemaIdxKey argKey )
	{
		BusModelBuffDelSubDep1 cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalDefSchemaId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffDelSubDep1> matchSet = new LinkedList<BusModelBuffDelSubDep1>();
		Iterator<BusModelBuffDelSubDep1> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffDelSubDep1> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffDelSubDep1)(schema.getTableDelSubDep1().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteDelSubDep1( Authorization, cur );
		}
	}

	@Override
	public void deleteDelSubDep1ByDelDepIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argRelationId )
	{
		BusModelBuffDelDepByDelDepIdxKey key = (BusModelBuffDelDepByDelDepIdxKey)schema.getBusModelBuffFactory().getFactoryDelDep().newByDelDepIdxKey();
		key.setRequiredRelationId( argRelationId );
		deleteDelSubDep1ByDelDepIdx( Authorization, key );
	}

	@Override
	public void deleteDelSubDep1ByDelDepIdx( ISecureAuthorization Authorization,
		IBusModelDelDepByDelDepIdxKey argKey )
	{
		BusModelBuffDelSubDep1 cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffDelSubDep1> matchSet = new LinkedList<BusModelBuffDelSubDep1>();
		Iterator<BusModelBuffDelSubDep1> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffDelSubDep1> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffDelSubDep1)(schema.getTableDelSubDep1().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteDelSubDep1( Authorization, cur );
		}
	}

	@Override
	public void deleteDelSubDep1ByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		BusModelBuffDelSubDep1 cur;
		LinkedList<BusModelBuffDelSubDep1> matchSet = new LinkedList<BusModelBuffDelSubDep1>();
		Iterator<BusModelBuffDelSubDep1> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffDelSubDep1> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffDelSubDep1)(schema.getTableDelSubDep1().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteDelSubDep1( Authorization, cur );
		}
	}

	@Override
	public void deleteDelSubDep1ByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argTenantId )
	{
		BusModelBuffScopeByTenantIdxKey key = (BusModelBuffScopeByTenantIdxKey)schema.getBusModelBuffFactory().getFactoryScope().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteDelSubDep1ByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteDelSubDep1ByTenantIdx( ISecureAuthorization Authorization,
		IBusModelScopeByTenantIdxKey argKey )
	{
		BusModelBuffDelSubDep1 cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffDelSubDep1> matchSet = new LinkedList<BusModelBuffDelSubDep1>();
		Iterator<BusModelBuffDelSubDep1> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffDelSubDep1> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffDelSubDep1)(schema.getTableDelSubDep1().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteDelSubDep1( Authorization, cur );
		}
	}
}

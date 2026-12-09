
// Description: Java 25 in-memory RAM DbIO implementation for DelSubDep3.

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
 *	BusModelRamDelSubDep3Table in-memory RAM DbIO implementation
 *	for DelSubDep3.
 */
public class BusModelRamDelSubDep3Table
	implements IBusModelDelSubDep3Table
{
	private IBusModelSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				BusModelBuffDelSubDep3 > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				BusModelBuffDelSubDep3 >();
	private Map< BusModelBuffDelSubDep3ByDelSubDep2IdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffDelSubDep3 >> dictByDelSubDep2Idx
		= new HashMap< BusModelBuffDelSubDep3ByDelSubDep2IdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffDelSubDep3 >>();
	private Map< BusModelBuffDelSubDep3ByUNameIdxKey,
			BusModelBuffDelSubDep3 > dictByUNameIdx
		= new HashMap< BusModelBuffDelSubDep3ByUNameIdxKey,
			BusModelBuffDelSubDep3 >();

	public BusModelRamDelSubDep3Table( IBusModelSchema argSchema ) {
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
	public IBusModelDelSubDep3 createDelSubDep3( ISecureAuthorization Authorization,
		IBusModelDelSubDep3 iBuff )
	{
		final String S_ProcName = "createDelSubDep3";
		
		BusModelBuffDelSubDep3 Buff = (BusModelBuffDelSubDep3)(schema.getTableDelDep().createDelDep( Authorization,
			iBuff ));
		$implCommaIJavaOptAtomType$ pkey;
		pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		BusModelBuffDelSubDep3ByDelSubDep2IdxKey keyDelSubDep2Idx = (BusModelBuffDelSubDep3ByDelSubDep2IdxKey)schema.getBusModelBuffFactory().getFactoryDelSubDep3().newByDelSubDep2IdxKey();
		keyDelSubDep2Idx.setRequiredDelSubDep2Id( Buff.getRequiredDelSubDep2Id() );

		BusModelBuffDelSubDep3ByUNameIdxKey keyUNameIdx = (BusModelBuffDelSubDep3ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryDelSubDep3().newByUNameIdxKey();
		keyUNameIdx.setRequiredDelSubDep2Id( Buff.getRequiredDelSubDep2Id() );
		keyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUNameIdx.containsKey( keyUNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"DelSubDep3UNameIdx",
				"DelSubDep3UNameIdx",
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
				if( null == schema.getTableDelSubDep2().readDerivedByIdIdx( Authorization,
						Buff.getRequiredDelSubDep2Id() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"DelSubDep2",
						"DelSubDep2",
						"DelSubDep2",
						"DelSubDep2",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, BusModelBuffDelSubDep3 > subdictDelSubDep2Idx;
		if( dictByDelSubDep2Idx.containsKey( keyDelSubDep2Idx ) ) {
			subdictDelSubDep2Idx = dictByDelSubDep2Idx.get( keyDelSubDep2Idx );
		}
		else {
			subdictDelSubDep2Idx = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffDelSubDep3 >();
			dictByDelSubDep2Idx.put( keyDelSubDep2Idx, subdictDelSubDep2Idx );
		}
		subdictDelSubDep2Idx.put( pkey, Buff );

		dictByUNameIdx.put( keyUNameIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IBusModelDelSubDep3.CLASS_CODE) {
				BusModelBuffDelSubDep3 retbuff = ((BusModelBuffDelSubDep3)(schema.getBusModelBuffFactory().getFactoryDelSubDep3().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IBusModelDelSubDep3 readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamDelSubDep3.readDerived";
		IBusModelDelSubDep3 buff;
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
	public IBusModelDelSubDep3 lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamDelSubDep3.lockDerived";
		IBusModelDelSubDep3 buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelDelSubDep3[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "BusModelRamDelSubDep3.readAllDerived";
		IBusModelDelSubDep3[] retList = new IBusModelDelSubDep3[ dictByPKey.values().size() ];
		Iterator< BusModelBuffDelSubDep3 > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IBusModelDelSubDep3[] readDerivedByTenantIdx( ISecureAuthorization Authorization,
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
			ArrayList<IBusModelDelSubDep3> filteredList = new ArrayList<IBusModelDelSubDep3>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelDelSubDep3 ) ) {
					filteredList.add( (IBusModelDelSubDep3)buff );
				}
			}
			return( filteredList.toArray( new IBusModelDelSubDep3[0] ) );
		}
	}

	@Override
	public IBusModelDelSubDep3[] readDerivedByDefSchemaIdx( ISecureAuthorization Authorization,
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
			ArrayList<IBusModelDelSubDep3> filteredList = new ArrayList<IBusModelDelSubDep3>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelDelSubDep3 ) ) {
					filteredList.add( (IBusModelDelSubDep3)buff );
				}
			}
			return( filteredList.toArray( new IBusModelDelSubDep3[0] ) );
		}
	}

	@Override
	public IBusModelDelSubDep3[] readDerivedByDelDepIdx( ISecureAuthorization Authorization,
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
			ArrayList<IBusModelDelSubDep3> filteredList = new ArrayList<IBusModelDelSubDep3>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelDelSubDep3 ) ) {
					filteredList.add( (IBusModelDelSubDep3)buff );
				}
			}
			return( filteredList.toArray( new IBusModelDelSubDep3[0] ) );
		}
	}

	@Override
	public IBusModelDelSubDep3[] readDerivedByDelSubDep2Idx( ISecureAuthorization Authorization,
		ICFKeyHash384 DelSubDep2Id )
	{
		final String S_ProcName = "BusModelRamDelSubDep3.readDerivedByDelSubDep2Idx";
		BusModelBuffDelSubDep3ByDelSubDep2IdxKey key = (BusModelBuffDelSubDep3ByDelSubDep2IdxKey)schema.getBusModelBuffFactory().getFactoryDelSubDep3().newByDelSubDep2IdxKey();

		key.setRequiredDelSubDep2Id( DelSubDep2Id );
		IBusModelDelSubDep3[] recArray;
		if( dictByDelSubDep2Idx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffDelSubDep3 > subdictDelSubDep2Idx
				= dictByDelSubDep2Idx.get( key );
			recArray = new IBusModelDelSubDep3[ subdictDelSubDep2Idx.size() ];
			Iterator< BusModelBuffDelSubDep3 > iter = subdictDelSubDep2Idx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffDelSubDep3 > subdictDelSubDep2Idx
				= new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffDelSubDep3 >();
			dictByDelSubDep2Idx.put( key, subdictDelSubDep2Idx );
			recArray = new IBusModelDelSubDep3[0];
		}
		return( recArray );
	}

	@Override
	public IBusModelDelSubDep3 readDerivedByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 DelSubDep2Id,
		String Name )
	{
		final String S_ProcName = "BusModelRamDelSubDep3.readDerivedByUNameIdx";
		BusModelBuffDelSubDep3ByUNameIdxKey key = (BusModelBuffDelSubDep3ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryDelSubDep3().newByUNameIdxKey();

		key.setRequiredDelSubDep2Id( DelSubDep2Id );
		key.setRequiredName( Name );
		IBusModelDelSubDep3 buff;
		if( dictByUNameIdx.containsKey( key ) ) {
			buff = dictByUNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelDelSubDep3 readDerivedByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "BusModelRamScope.readDerivedByIdIdx() ";
		IBusModelDelSubDep3 buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelDelSubDep3 readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamDelSubDep3.readRec";
		IBusModelDelSubDep3 buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IBusModelDelSubDep3.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelDelSubDep3 lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IBusModelDelSubDep3 buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IBusModelDelSubDep3.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelDelSubDep3[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "BusModelRamDelSubDep3.readAllRec";
		IBusModelDelSubDep3 buff;
		ArrayList<IBusModelDelSubDep3> filteredList = new ArrayList<IBusModelDelSubDep3>();
		IBusModelDelSubDep3[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelDelSubDep3.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IBusModelDelSubDep3[0] ) );
	}

	@Override
	public IBusModelDelSubDep3 readRecByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "BusModelRamScope.readRecByIdIdx() ";
		IBusModelDelSubDep3 buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == IBusModelScope.CLASS_CODE ) ) {
			return( (IBusModelDelSubDep3)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IBusModelDelSubDep3[] readRecByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TenantId )
	{
		final String S_ProcName = "BusModelRamScope.readRecByTenantIdx() ";
		IBusModelDelSubDep3 buff;
		ArrayList<IBusModelDelSubDep3> filteredList = new ArrayList<IBusModelDelSubDep3>();
		IBusModelDelSubDep3[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelScope.CLASS_CODE ) ) {
				filteredList.add( (IBusModelDelSubDep3)buff );
			}
		}
		return( filteredList.toArray( new IBusModelDelSubDep3[0] ) );
	}

	@Override
	public IBusModelDelSubDep3[] readRecByDefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 DefSchemaId )
	{
		final String S_ProcName = "BusModelRamDelDep.readRecByDefSchemaIdx() ";
		IBusModelDelSubDep3 buff;
		ArrayList<IBusModelDelSubDep3> filteredList = new ArrayList<IBusModelDelSubDep3>();
		IBusModelDelSubDep3[] buffList = readDerivedByDefSchemaIdx( Authorization,
			DefSchemaId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelDelDep.CLASS_CODE ) ) {
				filteredList.add( (IBusModelDelSubDep3)buff );
			}
		}
		return( filteredList.toArray( new IBusModelDelSubDep3[0] ) );
	}

	@Override
	public IBusModelDelSubDep3[] readRecByDelDepIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 RelationId )
	{
		final String S_ProcName = "BusModelRamDelDep.readRecByDelDepIdx() ";
		IBusModelDelSubDep3 buff;
		ArrayList<IBusModelDelSubDep3> filteredList = new ArrayList<IBusModelDelSubDep3>();
		IBusModelDelSubDep3[] buffList = readDerivedByDelDepIdx( Authorization,
			RelationId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelDelDep.CLASS_CODE ) ) {
				filteredList.add( (IBusModelDelSubDep3)buff );
			}
		}
		return( filteredList.toArray( new IBusModelDelSubDep3[0] ) );
	}

	@Override
	public IBusModelDelSubDep3[] readRecByDelSubDep2Idx( ISecureAuthorization Authorization,
		ICFKeyHash384 DelSubDep2Id )
	{
		final String S_ProcName = "BusModelRamDelSubDep3.readRecByDelSubDep2Idx() ";
		IBusModelDelSubDep3 buff;
		ArrayList<IBusModelDelSubDep3> filteredList = new ArrayList<IBusModelDelSubDep3>();
		IBusModelDelSubDep3[] buffList = readDerivedByDelSubDep2Idx( Authorization,
			DelSubDep2Id );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelDelSubDep3.CLASS_CODE ) ) {
				filteredList.add( (IBusModelDelSubDep3)buff );
			}
		}
		return( filteredList.toArray( new IBusModelDelSubDep3[0] ) );
	}

	@Override
	public IBusModelDelSubDep3 readRecByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 DelSubDep2Id,
		String Name )
	{
		final String S_ProcName = "BusModelRamDelSubDep3.readRecByUNameIdx() ";
		IBusModelDelSubDep3 buff = readDerivedByUNameIdx( Authorization,
			DelSubDep2Id,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IBusModelDelSubDep3.CLASS_CODE ) ) {
			return( (IBusModelDelSubDep3)buff );
		}
		else {
			return( null );
		}
	}

	public IBusModelDelSubDep3 updateDelSubDep3( ISecureAuthorization Authorization,
		IBusModelDelSubDep3 iBuff )
	{
		BusModelBuffDelSubDep3 Buff = (BusModelBuffDelSubDep3)(schema.getTableDelDep().updateDelDep( Authorization,	iBuff ));
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		BusModelBuffDelSubDep3 existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateDelSubDep3",
				"Existing record not found",
				"Existing record not found",
				"DelSubDep3",
				"DelSubDep3",
				pkey );
		}
		BusModelBuffDelSubDep3ByDelSubDep2IdxKey existingKeyDelSubDep2Idx = (BusModelBuffDelSubDep3ByDelSubDep2IdxKey)schema.getBusModelBuffFactory().getFactoryDelSubDep3().newByDelSubDep2IdxKey();
		existingKeyDelSubDep2Idx.setRequiredDelSubDep2Id( existing.getRequiredDelSubDep2Id() );

		BusModelBuffDelSubDep3ByDelSubDep2IdxKey newKeyDelSubDep2Idx = (BusModelBuffDelSubDep3ByDelSubDep2IdxKey)schema.getBusModelBuffFactory().getFactoryDelSubDep3().newByDelSubDep2IdxKey();
		newKeyDelSubDep2Idx.setRequiredDelSubDep2Id( Buff.getRequiredDelSubDep2Id() );

		BusModelBuffDelSubDep3ByUNameIdxKey existingKeyUNameIdx = (BusModelBuffDelSubDep3ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryDelSubDep3().newByUNameIdxKey();
		existingKeyUNameIdx.setRequiredDelSubDep2Id( existing.getRequiredDelSubDep2Id() );
		existingKeyUNameIdx.setRequiredName( existing.getRequiredName() );

		BusModelBuffDelSubDep3ByUNameIdxKey newKeyUNameIdx = (BusModelBuffDelSubDep3ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryDelSubDep3().newByUNameIdxKey();
		newKeyUNameIdx.setRequiredDelSubDep2Id( Buff.getRequiredDelSubDep2Id() );
		newKeyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyUNameIdx.equals( newKeyUNameIdx ) ) {
			if( dictByUNameIdx.containsKey( newKeyUNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateDelSubDep3",
					"DelSubDep3UNameIdx",
					"DelSubDep3UNameIdx",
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
						"updateDelSubDep3",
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
				if( null == schema.getTableDelSubDep2().readDerivedByIdIdx( Authorization,
						Buff.getRequiredDelSubDep2Id() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateDelSubDep3",
						"Container",
						"Container",
						"DelSubDep2",
						"DelSubDep2",
						"DelSubDep2",
						"DelSubDep2",
						null );
				}
			}
		}

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, BusModelBuffDelSubDep3 > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByDelSubDep2Idx.get( existingKeyDelSubDep2Idx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByDelSubDep2Idx.containsKey( newKeyDelSubDep2Idx ) ) {
			subdict = dictByDelSubDep2Idx.get( newKeyDelSubDep2Idx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffDelSubDep3 >();
			dictByDelSubDep2Idx.put( newKeyDelSubDep2Idx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByUNameIdx.remove( existingKeyUNameIdx );
		dictByUNameIdx.put( newKeyUNameIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteDelSubDep3( ISecureAuthorization Authorization,
		IBusModelDelSubDep3 iBuff )
	{
		final String S_ProcName = "BusModelRamDelSubDep3Table.deleteDelSubDep3() ";
		BusModelBuffDelSubDep3 Buff = (BusModelBuffDelSubDep3)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		BusModelBuffDelSubDep3 existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteDelSubDep3",
				pkey );
		}
		BusModelBuffDelSubDep3ByDelSubDep2IdxKey keyDelSubDep2Idx = (BusModelBuffDelSubDep3ByDelSubDep2IdxKey)schema.getBusModelBuffFactory().getFactoryDelSubDep3().newByDelSubDep2IdxKey();
		keyDelSubDep2Idx.setRequiredDelSubDep2Id( existing.getRequiredDelSubDep2Id() );

		BusModelBuffDelSubDep3ByUNameIdxKey keyUNameIdx = (BusModelBuffDelSubDep3ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryDelSubDep3().newByUNameIdxKey();
		keyUNameIdx.setRequiredDelSubDep2Id( existing.getRequiredDelSubDep2Id() );
		keyUNameIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, BusModelBuffDelSubDep3 > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByDelSubDep2Idx.get( keyDelSubDep2Idx );
		subdict.remove( pkey );

		dictByUNameIdx.remove( keyUNameIdx );

		schema.getTableDelDep().deleteDelDep( Authorization,
			Buff );
	}
	@Override
	public void deleteDelSubDep3ByDelSubDep2Idx( ISecureAuthorization Authorization,
		ICFKeyHash384 argDelSubDep2Id )
	{
		BusModelBuffDelSubDep3ByDelSubDep2IdxKey key = (BusModelBuffDelSubDep3ByDelSubDep2IdxKey)schema.getBusModelBuffFactory().getFactoryDelSubDep3().newByDelSubDep2IdxKey();
		key.setRequiredDelSubDep2Id( argDelSubDep2Id );
		deleteDelSubDep3ByDelSubDep2Idx( Authorization, key );
	}

	@Override
	public void deleteDelSubDep3ByDelSubDep2Idx( ISecureAuthorization Authorization,
		IBusModelDelSubDep3ByDelSubDep2IdxKey argKey )
	{
		BusModelBuffDelSubDep3 cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffDelSubDep3> matchSet = new LinkedList<BusModelBuffDelSubDep3>();
		Iterator<BusModelBuffDelSubDep3> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffDelSubDep3> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffDelSubDep3)(schema.getTableDelSubDep3().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteDelSubDep3( Authorization, cur );
		}
	}

	@Override
	public void deleteDelSubDep3ByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argDelSubDep2Id,
		String argName )
	{
		BusModelBuffDelSubDep3ByUNameIdxKey key = (BusModelBuffDelSubDep3ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryDelSubDep3().newByUNameIdxKey();
		key.setRequiredDelSubDep2Id( argDelSubDep2Id );
		key.setRequiredName( argName );
		deleteDelSubDep3ByUNameIdx( Authorization, key );
	}

	@Override
	public void deleteDelSubDep3ByUNameIdx( ISecureAuthorization Authorization,
		IBusModelDelSubDep3ByUNameIdxKey argKey )
	{
		BusModelBuffDelSubDep3 cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffDelSubDep3> matchSet = new LinkedList<BusModelBuffDelSubDep3>();
		Iterator<BusModelBuffDelSubDep3> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffDelSubDep3> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffDelSubDep3)(schema.getTableDelSubDep3().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteDelSubDep3( Authorization, cur );
		}
	}

	@Override
	public void deleteDelSubDep3ByDefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argDefSchemaId )
	{
		BusModelBuffDelDepByDefSchemaIdxKey key = (BusModelBuffDelDepByDefSchemaIdxKey)schema.getBusModelBuffFactory().getFactoryDelDep().newByDefSchemaIdxKey();
		key.setOptionalDefSchemaId( argDefSchemaId );
		deleteDelSubDep3ByDefSchemaIdx( Authorization, key );
	}

	@Override
	public void deleteDelSubDep3ByDefSchemaIdx( ISecureAuthorization Authorization,
		IBusModelDelDepByDefSchemaIdxKey argKey )
	{
		BusModelBuffDelSubDep3 cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalDefSchemaId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffDelSubDep3> matchSet = new LinkedList<BusModelBuffDelSubDep3>();
		Iterator<BusModelBuffDelSubDep3> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffDelSubDep3> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffDelSubDep3)(schema.getTableDelSubDep3().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteDelSubDep3( Authorization, cur );
		}
	}

	@Override
	public void deleteDelSubDep3ByDelDepIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argRelationId )
	{
		BusModelBuffDelDepByDelDepIdxKey key = (BusModelBuffDelDepByDelDepIdxKey)schema.getBusModelBuffFactory().getFactoryDelDep().newByDelDepIdxKey();
		key.setRequiredRelationId( argRelationId );
		deleteDelSubDep3ByDelDepIdx( Authorization, key );
	}

	@Override
	public void deleteDelSubDep3ByDelDepIdx( ISecureAuthorization Authorization,
		IBusModelDelDepByDelDepIdxKey argKey )
	{
		BusModelBuffDelSubDep3 cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffDelSubDep3> matchSet = new LinkedList<BusModelBuffDelSubDep3>();
		Iterator<BusModelBuffDelSubDep3> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffDelSubDep3> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffDelSubDep3)(schema.getTableDelSubDep3().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteDelSubDep3( Authorization, cur );
		}
	}

	@Override
	public void deleteDelSubDep3ByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		BusModelBuffDelSubDep3 cur;
		LinkedList<BusModelBuffDelSubDep3> matchSet = new LinkedList<BusModelBuffDelSubDep3>();
		Iterator<BusModelBuffDelSubDep3> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffDelSubDep3> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffDelSubDep3)(schema.getTableDelSubDep3().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteDelSubDep3( Authorization, cur );
		}
	}

	@Override
	public void deleteDelSubDep3ByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argTenantId )
	{
		BusModelBuffScopeByTenantIdxKey key = (BusModelBuffScopeByTenantIdxKey)schema.getBusModelBuffFactory().getFactoryScope().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteDelSubDep3ByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteDelSubDep3ByTenantIdx( ISecureAuthorization Authorization,
		IBusModelScopeByTenantIdxKey argKey )
	{
		BusModelBuffDelSubDep3 cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffDelSubDep3> matchSet = new LinkedList<BusModelBuffDelSubDep3>();
		Iterator<BusModelBuffDelSubDep3> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffDelSubDep3> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffDelSubDep3)(schema.getTableDelSubDep3().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteDelSubDep3( Authorization, cur );
		}
	}
}

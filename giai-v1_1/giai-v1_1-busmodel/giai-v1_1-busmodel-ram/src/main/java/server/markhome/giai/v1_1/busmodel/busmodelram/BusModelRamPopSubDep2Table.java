
// Description: Java 25 in-memory RAM DbIO implementation for PopSubDep2.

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
 *	BusModelRamPopSubDep2Table in-memory RAM DbIO implementation
 *	for PopSubDep2.
 */
public class BusModelRamPopSubDep2Table
	implements IBusModelPopSubDep2Table
{
	private IBusModelSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				BusModelBuffPopSubDep2 > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				BusModelBuffPopSubDep2 >();
	private Map< BusModelBuffPopSubDep2ByPopSubDep1IdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffPopSubDep2 >> dictByPopSubDep1Idx
		= new HashMap< BusModelBuffPopSubDep2ByPopSubDep1IdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffPopSubDep2 >>();
	private Map< BusModelBuffPopSubDep2ByUNameIdxKey,
			BusModelBuffPopSubDep2 > dictByUNameIdx
		= new HashMap< BusModelBuffPopSubDep2ByUNameIdxKey,
			BusModelBuffPopSubDep2 >();

	public BusModelRamPopSubDep2Table( IBusModelSchema argSchema ) {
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
	public IBusModelPopSubDep2 createPopSubDep2( ISecureAuthorization Authorization,
		IBusModelPopSubDep2 iBuff )
	{
		final String S_ProcName = "createPopSubDep2";
		
		BusModelBuffPopSubDep2 Buff = (BusModelBuffPopSubDep2)(schema.getTablePopDep().createPopDep( Authorization,
			iBuff ));
		$implCommaIJavaOptAtomType$ pkey;
		pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		BusModelBuffPopSubDep2ByPopSubDep1IdxKey keyPopSubDep1Idx = (BusModelBuffPopSubDep2ByPopSubDep1IdxKey)schema.getBusModelBuffFactory().getFactoryPopSubDep2().newByPopSubDep1IdxKey();
		keyPopSubDep1Idx.setRequiredPopSubDep1Id( Buff.getRequiredPopSubDep1Id() );

		BusModelBuffPopSubDep2ByUNameIdxKey keyUNameIdx = (BusModelBuffPopSubDep2ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryPopSubDep2().newByUNameIdxKey();
		keyUNameIdx.setRequiredPopSubDep1Id( Buff.getRequiredPopSubDep1Id() );
		keyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUNameIdx.containsKey( keyUNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"PopSubDep2UNameIdx",
				"PopSubDep2UNameIdx",
				keyUNameIdx );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTablePopDep().readDerivedByIdIdx( Authorization,
						Buff.getRequiredId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"PopDep",
						"PopDep",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTablePopSubDep1().readDerivedByIdIdx( Authorization,
						Buff.getRequiredPopSubDep1Id() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"PopSubDep1",
						"PopSubDep1",
						"PopSubDep1",
						"PopSubDep1",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, BusModelBuffPopSubDep2 > subdictPopSubDep1Idx;
		if( dictByPopSubDep1Idx.containsKey( keyPopSubDep1Idx ) ) {
			subdictPopSubDep1Idx = dictByPopSubDep1Idx.get( keyPopSubDep1Idx );
		}
		else {
			subdictPopSubDep1Idx = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffPopSubDep2 >();
			dictByPopSubDep1Idx.put( keyPopSubDep1Idx, subdictPopSubDep1Idx );
		}
		subdictPopSubDep1Idx.put( pkey, Buff );

		dictByUNameIdx.put( keyUNameIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IBusModelPopSubDep2.CLASS_CODE) {
				BusModelBuffPopSubDep2 retbuff = ((BusModelBuffPopSubDep2)(schema.getBusModelBuffFactory().getFactoryPopSubDep2().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IBusModelPopSubDep2 readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamPopSubDep2.readDerived";
		IBusModelPopSubDep2 buff;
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
	public IBusModelPopSubDep2 lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamPopSubDep2.lockDerived";
		IBusModelPopSubDep2 buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelPopSubDep2[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "BusModelRamPopSubDep2.readAllDerived";
		IBusModelPopSubDep2[] retList = new IBusModelPopSubDep2[ dictByPKey.values().size() ];
		Iterator< BusModelBuffPopSubDep2 > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IBusModelPopSubDep2[] readDerivedByTenantIdx( ISecureAuthorization Authorization,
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
			ArrayList<IBusModelPopSubDep2> filteredList = new ArrayList<IBusModelPopSubDep2>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelPopSubDep2 ) ) {
					filteredList.add( (IBusModelPopSubDep2)buff );
				}
			}
			return( filteredList.toArray( new IBusModelPopSubDep2[0] ) );
		}
	}

	@Override
	public IBusModelPopSubDep2[] readDerivedByRelationIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 RelationId )
	{
		final String S_ProcName = "BusModelRamPopDep.readDerivedByRelationIdx";
		IBusModelPopDep buffList[] = schema.getTablePopDep().readDerivedByRelationIdx( Authorization,
			RelationId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IBusModelPopDep buff;
			ArrayList<IBusModelPopSubDep2> filteredList = new ArrayList<IBusModelPopSubDep2>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelPopSubDep2 ) ) {
					filteredList.add( (IBusModelPopSubDep2)buff );
				}
			}
			return( filteredList.toArray( new IBusModelPopSubDep2[0] ) );
		}
	}

	@Override
	public IBusModelPopSubDep2[] readDerivedByDefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 DefSchemaId )
	{
		final String S_ProcName = "BusModelRamPopDep.readDerivedByDefSchemaIdx";
		IBusModelPopDep buffList[] = schema.getTablePopDep().readDerivedByDefSchemaIdx( Authorization,
			DefSchemaId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IBusModelPopDep buff;
			ArrayList<IBusModelPopSubDep2> filteredList = new ArrayList<IBusModelPopSubDep2>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelPopSubDep2 ) ) {
					filteredList.add( (IBusModelPopSubDep2)buff );
				}
			}
			return( filteredList.toArray( new IBusModelPopSubDep2[0] ) );
		}
	}

	@Override
	public IBusModelPopSubDep2[] readDerivedByPopSubDep1Idx( ISecureAuthorization Authorization,
		ICFKeyHash384 PopSubDep1Id )
	{
		final String S_ProcName = "BusModelRamPopSubDep2.readDerivedByPopSubDep1Idx";
		BusModelBuffPopSubDep2ByPopSubDep1IdxKey key = (BusModelBuffPopSubDep2ByPopSubDep1IdxKey)schema.getBusModelBuffFactory().getFactoryPopSubDep2().newByPopSubDep1IdxKey();

		key.setRequiredPopSubDep1Id( PopSubDep1Id );
		IBusModelPopSubDep2[] recArray;
		if( dictByPopSubDep1Idx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffPopSubDep2 > subdictPopSubDep1Idx
				= dictByPopSubDep1Idx.get( key );
			recArray = new IBusModelPopSubDep2[ subdictPopSubDep1Idx.size() ];
			Iterator< BusModelBuffPopSubDep2 > iter = subdictPopSubDep1Idx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffPopSubDep2 > subdictPopSubDep1Idx
				= new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffPopSubDep2 >();
			dictByPopSubDep1Idx.put( key, subdictPopSubDep1Idx );
			recArray = new IBusModelPopSubDep2[0];
		}
		return( recArray );
	}

	@Override
	public IBusModelPopSubDep2 readDerivedByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 PopSubDep1Id,
		String Name )
	{
		final String S_ProcName = "BusModelRamPopSubDep2.readDerivedByUNameIdx";
		BusModelBuffPopSubDep2ByUNameIdxKey key = (BusModelBuffPopSubDep2ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryPopSubDep2().newByUNameIdxKey();

		key.setRequiredPopSubDep1Id( PopSubDep1Id );
		key.setRequiredName( Name );
		IBusModelPopSubDep2 buff;
		if( dictByUNameIdx.containsKey( key ) ) {
			buff = dictByUNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelPopSubDep2 readDerivedByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "BusModelRamScope.readDerivedByIdIdx() ";
		IBusModelPopSubDep2 buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelPopSubDep2 readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamPopSubDep2.readRec";
		IBusModelPopSubDep2 buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IBusModelPopSubDep2.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelPopSubDep2 lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IBusModelPopSubDep2 buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IBusModelPopSubDep2.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelPopSubDep2[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "BusModelRamPopSubDep2.readAllRec";
		IBusModelPopSubDep2 buff;
		ArrayList<IBusModelPopSubDep2> filteredList = new ArrayList<IBusModelPopSubDep2>();
		IBusModelPopSubDep2[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelPopSubDep2.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IBusModelPopSubDep2[0] ) );
	}

	@Override
	public IBusModelPopSubDep2 readRecByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "BusModelRamScope.readRecByIdIdx() ";
		IBusModelPopSubDep2 buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == IBusModelScope.CLASS_CODE ) ) {
			return( (IBusModelPopSubDep2)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IBusModelPopSubDep2[] readRecByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TenantId )
	{
		final String S_ProcName = "BusModelRamScope.readRecByTenantIdx() ";
		IBusModelPopSubDep2 buff;
		ArrayList<IBusModelPopSubDep2> filteredList = new ArrayList<IBusModelPopSubDep2>();
		IBusModelPopSubDep2[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelScope.CLASS_CODE ) ) {
				filteredList.add( (IBusModelPopSubDep2)buff );
			}
		}
		return( filteredList.toArray( new IBusModelPopSubDep2[0] ) );
	}

	@Override
	public IBusModelPopSubDep2[] readRecByRelationIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 RelationId )
	{
		final String S_ProcName = "BusModelRamPopDep.readRecByRelationIdx() ";
		IBusModelPopSubDep2 buff;
		ArrayList<IBusModelPopSubDep2> filteredList = new ArrayList<IBusModelPopSubDep2>();
		IBusModelPopSubDep2[] buffList = readDerivedByRelationIdx( Authorization,
			RelationId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelPopDep.CLASS_CODE ) ) {
				filteredList.add( (IBusModelPopSubDep2)buff );
			}
		}
		return( filteredList.toArray( new IBusModelPopSubDep2[0] ) );
	}

	@Override
	public IBusModelPopSubDep2[] readRecByDefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 DefSchemaId )
	{
		final String S_ProcName = "BusModelRamPopDep.readRecByDefSchemaIdx() ";
		IBusModelPopSubDep2 buff;
		ArrayList<IBusModelPopSubDep2> filteredList = new ArrayList<IBusModelPopSubDep2>();
		IBusModelPopSubDep2[] buffList = readDerivedByDefSchemaIdx( Authorization,
			DefSchemaId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelPopDep.CLASS_CODE ) ) {
				filteredList.add( (IBusModelPopSubDep2)buff );
			}
		}
		return( filteredList.toArray( new IBusModelPopSubDep2[0] ) );
	}

	@Override
	public IBusModelPopSubDep2[] readRecByPopSubDep1Idx( ISecureAuthorization Authorization,
		ICFKeyHash384 PopSubDep1Id )
	{
		final String S_ProcName = "BusModelRamPopSubDep2.readRecByPopSubDep1Idx() ";
		IBusModelPopSubDep2 buff;
		ArrayList<IBusModelPopSubDep2> filteredList = new ArrayList<IBusModelPopSubDep2>();
		IBusModelPopSubDep2[] buffList = readDerivedByPopSubDep1Idx( Authorization,
			PopSubDep1Id );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelPopSubDep2.CLASS_CODE ) ) {
				filteredList.add( (IBusModelPopSubDep2)buff );
			}
		}
		return( filteredList.toArray( new IBusModelPopSubDep2[0] ) );
	}

	@Override
	public IBusModelPopSubDep2 readRecByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 PopSubDep1Id,
		String Name )
	{
		final String S_ProcName = "BusModelRamPopSubDep2.readRecByUNameIdx() ";
		IBusModelPopSubDep2 buff = readDerivedByUNameIdx( Authorization,
			PopSubDep1Id,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IBusModelPopSubDep2.CLASS_CODE ) ) {
			return( (IBusModelPopSubDep2)buff );
		}
		else {
			return( null );
		}
	}

	public IBusModelPopSubDep2 updatePopSubDep2( ISecureAuthorization Authorization,
		IBusModelPopSubDep2 iBuff )
	{
		BusModelBuffPopSubDep2 Buff = (BusModelBuffPopSubDep2)(schema.getTablePopDep().updatePopDep( Authorization,	iBuff ));
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		BusModelBuffPopSubDep2 existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updatePopSubDep2",
				"Existing record not found",
				"Existing record not found",
				"PopSubDep2",
				"PopSubDep2",
				pkey );
		}
		BusModelBuffPopSubDep2ByPopSubDep1IdxKey existingKeyPopSubDep1Idx = (BusModelBuffPopSubDep2ByPopSubDep1IdxKey)schema.getBusModelBuffFactory().getFactoryPopSubDep2().newByPopSubDep1IdxKey();
		existingKeyPopSubDep1Idx.setRequiredPopSubDep1Id( existing.getRequiredPopSubDep1Id() );

		BusModelBuffPopSubDep2ByPopSubDep1IdxKey newKeyPopSubDep1Idx = (BusModelBuffPopSubDep2ByPopSubDep1IdxKey)schema.getBusModelBuffFactory().getFactoryPopSubDep2().newByPopSubDep1IdxKey();
		newKeyPopSubDep1Idx.setRequiredPopSubDep1Id( Buff.getRequiredPopSubDep1Id() );

		BusModelBuffPopSubDep2ByUNameIdxKey existingKeyUNameIdx = (BusModelBuffPopSubDep2ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryPopSubDep2().newByUNameIdxKey();
		existingKeyUNameIdx.setRequiredPopSubDep1Id( existing.getRequiredPopSubDep1Id() );
		existingKeyUNameIdx.setRequiredName( existing.getRequiredName() );

		BusModelBuffPopSubDep2ByUNameIdxKey newKeyUNameIdx = (BusModelBuffPopSubDep2ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryPopSubDep2().newByUNameIdxKey();
		newKeyUNameIdx.setRequiredPopSubDep1Id( Buff.getRequiredPopSubDep1Id() );
		newKeyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyUNameIdx.equals( newKeyUNameIdx ) ) {
			if( dictByUNameIdx.containsKey( newKeyUNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updatePopSubDep2",
					"PopSubDep2UNameIdx",
					"PopSubDep2UNameIdx",
					newKeyUNameIdx );
			}
		}

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTablePopDep().readDerivedByIdIdx( Authorization,
						Buff.getRequiredId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updatePopSubDep2",
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"PopDep",
						"PopDep",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTablePopSubDep1().readDerivedByIdIdx( Authorization,
						Buff.getRequiredPopSubDep1Id() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updatePopSubDep2",
						"Container",
						"Container",
						"PopSubDep1",
						"PopSubDep1",
						"PopSubDep1",
						"PopSubDep1",
						null );
				}
			}
		}

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, BusModelBuffPopSubDep2 > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByPopSubDep1Idx.get( existingKeyPopSubDep1Idx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByPopSubDep1Idx.containsKey( newKeyPopSubDep1Idx ) ) {
			subdict = dictByPopSubDep1Idx.get( newKeyPopSubDep1Idx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffPopSubDep2 >();
			dictByPopSubDep1Idx.put( newKeyPopSubDep1Idx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByUNameIdx.remove( existingKeyUNameIdx );
		dictByUNameIdx.put( newKeyUNameIdx, Buff );

		return(Buff);
	}

	@Override
	public void deletePopSubDep2( ISecureAuthorization Authorization,
		IBusModelPopSubDep2 iBuff )
	{
		final String S_ProcName = "BusModelRamPopSubDep2Table.deletePopSubDep2() ";
		BusModelBuffPopSubDep2 Buff = (BusModelBuffPopSubDep2)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		BusModelBuffPopSubDep2 existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deletePopSubDep2",
				pkey );
		}
		// Short circuit self-referential code to prevent stack overflows
		Object arrCheckPopDep[] = schema.getTablePopSubDep3().readDerivedByPopSubDep2Idx( Authorization,
						existing.getRequiredId() );
		if( arrCheckPopDep.length > 0 ) {
			schema.getTablePopSubDep3().deletePopSubDep3ByPopSubDep2Idx( Authorization,
						existing.getRequiredId() );
		}
		BusModelBuffPopSubDep2ByPopSubDep1IdxKey keyPopSubDep1Idx = (BusModelBuffPopSubDep2ByPopSubDep1IdxKey)schema.getBusModelBuffFactory().getFactoryPopSubDep2().newByPopSubDep1IdxKey();
		keyPopSubDep1Idx.setRequiredPopSubDep1Id( existing.getRequiredPopSubDep1Id() );

		BusModelBuffPopSubDep2ByUNameIdxKey keyUNameIdx = (BusModelBuffPopSubDep2ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryPopSubDep2().newByUNameIdxKey();
		keyUNameIdx.setRequiredPopSubDep1Id( existing.getRequiredPopSubDep1Id() );
		keyUNameIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, BusModelBuffPopSubDep2 > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByPopSubDep1Idx.get( keyPopSubDep1Idx );
		subdict.remove( pkey );

		dictByUNameIdx.remove( keyUNameIdx );

		schema.getTablePopDep().deletePopDep( Authorization,
			Buff );
	}
	@Override
	public void deletePopSubDep2ByPopSubDep1Idx( ISecureAuthorization Authorization,
		ICFKeyHash384 argPopSubDep1Id )
	{
		BusModelBuffPopSubDep2ByPopSubDep1IdxKey key = (BusModelBuffPopSubDep2ByPopSubDep1IdxKey)schema.getBusModelBuffFactory().getFactoryPopSubDep2().newByPopSubDep1IdxKey();
		key.setRequiredPopSubDep1Id( argPopSubDep1Id );
		deletePopSubDep2ByPopSubDep1Idx( Authorization, key );
	}

	@Override
	public void deletePopSubDep2ByPopSubDep1Idx( ISecureAuthorization Authorization,
		IBusModelPopSubDep2ByPopSubDep1IdxKey argKey )
	{
		BusModelBuffPopSubDep2 cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffPopSubDep2> matchSet = new LinkedList<BusModelBuffPopSubDep2>();
		Iterator<BusModelBuffPopSubDep2> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffPopSubDep2> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffPopSubDep2)(schema.getTablePopSubDep2().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deletePopSubDep2( Authorization, cur );
		}
	}

	@Override
	public void deletePopSubDep2ByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argPopSubDep1Id,
		String argName )
	{
		BusModelBuffPopSubDep2ByUNameIdxKey key = (BusModelBuffPopSubDep2ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryPopSubDep2().newByUNameIdxKey();
		key.setRequiredPopSubDep1Id( argPopSubDep1Id );
		key.setRequiredName( argName );
		deletePopSubDep2ByUNameIdx( Authorization, key );
	}

	@Override
	public void deletePopSubDep2ByUNameIdx( ISecureAuthorization Authorization,
		IBusModelPopSubDep2ByUNameIdxKey argKey )
	{
		BusModelBuffPopSubDep2 cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffPopSubDep2> matchSet = new LinkedList<BusModelBuffPopSubDep2>();
		Iterator<BusModelBuffPopSubDep2> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffPopSubDep2> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffPopSubDep2)(schema.getTablePopSubDep2().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deletePopSubDep2( Authorization, cur );
		}
	}

	@Override
	public void deletePopSubDep2ByRelationIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argRelationId )
	{
		BusModelBuffPopDepByRelationIdxKey key = (BusModelBuffPopDepByRelationIdxKey)schema.getBusModelBuffFactory().getFactoryPopDep().newByRelationIdxKey();
		key.setRequiredRelationId( argRelationId );
		deletePopSubDep2ByRelationIdx( Authorization, key );
	}

	@Override
	public void deletePopSubDep2ByRelationIdx( ISecureAuthorization Authorization,
		IBusModelPopDepByRelationIdxKey argKey )
	{
		BusModelBuffPopSubDep2 cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffPopSubDep2> matchSet = new LinkedList<BusModelBuffPopSubDep2>();
		Iterator<BusModelBuffPopSubDep2> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffPopSubDep2> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffPopSubDep2)(schema.getTablePopSubDep2().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deletePopSubDep2( Authorization, cur );
		}
	}

	@Override
	public void deletePopSubDep2ByDefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argDefSchemaId )
	{
		BusModelBuffPopDepByDefSchemaIdxKey key = (BusModelBuffPopDepByDefSchemaIdxKey)schema.getBusModelBuffFactory().getFactoryPopDep().newByDefSchemaIdxKey();
		key.setOptionalDefSchemaId( argDefSchemaId );
		deletePopSubDep2ByDefSchemaIdx( Authorization, key );
	}

	@Override
	public void deletePopSubDep2ByDefSchemaIdx( ISecureAuthorization Authorization,
		IBusModelPopDepByDefSchemaIdxKey argKey )
	{
		BusModelBuffPopSubDep2 cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalDefSchemaId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffPopSubDep2> matchSet = new LinkedList<BusModelBuffPopSubDep2>();
		Iterator<BusModelBuffPopSubDep2> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffPopSubDep2> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffPopSubDep2)(schema.getTablePopSubDep2().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deletePopSubDep2( Authorization, cur );
		}
	}

	@Override
	public void deletePopSubDep2ByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		BusModelBuffPopSubDep2 cur;
		LinkedList<BusModelBuffPopSubDep2> matchSet = new LinkedList<BusModelBuffPopSubDep2>();
		Iterator<BusModelBuffPopSubDep2> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffPopSubDep2> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffPopSubDep2)(schema.getTablePopSubDep2().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deletePopSubDep2( Authorization, cur );
		}
	}

	@Override
	public void deletePopSubDep2ByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argTenantId )
	{
		BusModelBuffScopeByTenantIdxKey key = (BusModelBuffScopeByTenantIdxKey)schema.getBusModelBuffFactory().getFactoryScope().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deletePopSubDep2ByTenantIdx( Authorization, key );
	}

	@Override
	public void deletePopSubDep2ByTenantIdx( ISecureAuthorization Authorization,
		IBusModelScopeByTenantIdxKey argKey )
	{
		BusModelBuffPopSubDep2 cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffPopSubDep2> matchSet = new LinkedList<BusModelBuffPopSubDep2>();
		Iterator<BusModelBuffPopSubDep2> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffPopSubDep2> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffPopSubDep2)(schema.getTablePopSubDep2().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deletePopSubDep2( Authorization, cur );
		}
	}
}

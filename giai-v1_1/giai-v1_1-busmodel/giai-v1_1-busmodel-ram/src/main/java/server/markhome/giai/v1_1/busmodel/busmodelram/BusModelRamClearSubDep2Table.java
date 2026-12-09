
// Description: Java 25 in-memory RAM DbIO implementation for ClearSubDep2.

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
 *	BusModelRamClearSubDep2Table in-memory RAM DbIO implementation
 *	for ClearSubDep2.
 */
public class BusModelRamClearSubDep2Table
	implements IBusModelClearSubDep2Table
{
	private IBusModelSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				BusModelBuffClearSubDep2 > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				BusModelBuffClearSubDep2 >();
	private Map< BusModelBuffClearSubDep2ByClearSubDep1IdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffClearSubDep2 >> dictByClearSubDep1Idx
		= new HashMap< BusModelBuffClearSubDep2ByClearSubDep1IdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffClearSubDep2 >>();
	private Map< BusModelBuffClearSubDep2ByUNameIdxKey,
			BusModelBuffClearSubDep2 > dictByUNameIdx
		= new HashMap< BusModelBuffClearSubDep2ByUNameIdxKey,
			BusModelBuffClearSubDep2 >();

	public BusModelRamClearSubDep2Table( IBusModelSchema argSchema ) {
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
	public IBusModelClearSubDep2 createClearSubDep2( ISecureAuthorization Authorization,
		IBusModelClearSubDep2 iBuff )
	{
		final String S_ProcName = "createClearSubDep2";
		
		BusModelBuffClearSubDep2 Buff = (BusModelBuffClearSubDep2)(schema.getTableClearDep().createClearDep( Authorization,
			iBuff ));
		$implCommaIJavaOptAtomType$ pkey;
		pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		BusModelBuffClearSubDep2ByClearSubDep1IdxKey keyClearSubDep1Idx = (BusModelBuffClearSubDep2ByClearSubDep1IdxKey)schema.getBusModelBuffFactory().getFactoryClearSubDep2().newByClearSubDep1IdxKey();
		keyClearSubDep1Idx.setRequiredClearSubDep1Id( Buff.getRequiredClearSubDep1Id() );

		BusModelBuffClearSubDep2ByUNameIdxKey keyUNameIdx = (BusModelBuffClearSubDep2ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryClearSubDep2().newByUNameIdxKey();
		keyUNameIdx.setRequiredClearSubDep1Id( Buff.getRequiredClearSubDep1Id() );
		keyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUNameIdx.containsKey( keyUNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"ClearSubDep2UNameIdx",
				"ClearSubDep2UNameIdx",
				keyUNameIdx );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableClearDep().readDerivedByIdIdx( Authorization,
						Buff.getRequiredId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"ClearDep",
						"ClearDep",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableClearSubDep1().readDerivedByIdIdx( Authorization,
						Buff.getRequiredClearSubDep1Id() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"ClearSubDep1",
						"ClearSubDep1",
						"ClearSubDep1",
						"ClearSubDep1",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, BusModelBuffClearSubDep2 > subdictClearSubDep1Idx;
		if( dictByClearSubDep1Idx.containsKey( keyClearSubDep1Idx ) ) {
			subdictClearSubDep1Idx = dictByClearSubDep1Idx.get( keyClearSubDep1Idx );
		}
		else {
			subdictClearSubDep1Idx = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffClearSubDep2 >();
			dictByClearSubDep1Idx.put( keyClearSubDep1Idx, subdictClearSubDep1Idx );
		}
		subdictClearSubDep1Idx.put( pkey, Buff );

		dictByUNameIdx.put( keyUNameIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IBusModelClearSubDep2.CLASS_CODE) {
				BusModelBuffClearSubDep2 retbuff = ((BusModelBuffClearSubDep2)(schema.getBusModelBuffFactory().getFactoryClearSubDep2().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IBusModelClearSubDep2 readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamClearSubDep2.readDerived";
		IBusModelClearSubDep2 buff;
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
	public IBusModelClearSubDep2 lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamClearSubDep2.lockDerived";
		IBusModelClearSubDep2 buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelClearSubDep2[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "BusModelRamClearSubDep2.readAllDerived";
		IBusModelClearSubDep2[] retList = new IBusModelClearSubDep2[ dictByPKey.values().size() ];
		Iterator< BusModelBuffClearSubDep2 > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IBusModelClearSubDep2[] readDerivedByTenantIdx( ISecureAuthorization Authorization,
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
			ArrayList<IBusModelClearSubDep2> filteredList = new ArrayList<IBusModelClearSubDep2>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelClearSubDep2 ) ) {
					filteredList.add( (IBusModelClearSubDep2)buff );
				}
			}
			return( filteredList.toArray( new IBusModelClearSubDep2[0] ) );
		}
	}

	@Override
	public IBusModelClearSubDep2[] readDerivedByClearDepIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 RelationId )
	{
		final String S_ProcName = "BusModelRamClearDep.readDerivedByClearDepIdx";
		IBusModelClearDep buffList[] = schema.getTableClearDep().readDerivedByClearDepIdx( Authorization,
			RelationId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IBusModelClearDep buff;
			ArrayList<IBusModelClearSubDep2> filteredList = new ArrayList<IBusModelClearSubDep2>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelClearSubDep2 ) ) {
					filteredList.add( (IBusModelClearSubDep2)buff );
				}
			}
			return( filteredList.toArray( new IBusModelClearSubDep2[0] ) );
		}
	}

	@Override
	public IBusModelClearSubDep2[] readDerivedByDefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 DefSchemaId )
	{
		final String S_ProcName = "BusModelRamClearDep.readDerivedByDefSchemaIdx";
		IBusModelClearDep buffList[] = schema.getTableClearDep().readDerivedByDefSchemaIdx( Authorization,
			DefSchemaId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IBusModelClearDep buff;
			ArrayList<IBusModelClearSubDep2> filteredList = new ArrayList<IBusModelClearSubDep2>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelClearSubDep2 ) ) {
					filteredList.add( (IBusModelClearSubDep2)buff );
				}
			}
			return( filteredList.toArray( new IBusModelClearSubDep2[0] ) );
		}
	}

	@Override
	public IBusModelClearSubDep2[] readDerivedByClearSubDep1Idx( ISecureAuthorization Authorization,
		ICFKeyHash384 ClearSubDep1Id )
	{
		final String S_ProcName = "BusModelRamClearSubDep2.readDerivedByClearSubDep1Idx";
		BusModelBuffClearSubDep2ByClearSubDep1IdxKey key = (BusModelBuffClearSubDep2ByClearSubDep1IdxKey)schema.getBusModelBuffFactory().getFactoryClearSubDep2().newByClearSubDep1IdxKey();

		key.setRequiredClearSubDep1Id( ClearSubDep1Id );
		IBusModelClearSubDep2[] recArray;
		if( dictByClearSubDep1Idx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffClearSubDep2 > subdictClearSubDep1Idx
				= dictByClearSubDep1Idx.get( key );
			recArray = new IBusModelClearSubDep2[ subdictClearSubDep1Idx.size() ];
			Iterator< BusModelBuffClearSubDep2 > iter = subdictClearSubDep1Idx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffClearSubDep2 > subdictClearSubDep1Idx
				= new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffClearSubDep2 >();
			dictByClearSubDep1Idx.put( key, subdictClearSubDep1Idx );
			recArray = new IBusModelClearSubDep2[0];
		}
		return( recArray );
	}

	@Override
	public IBusModelClearSubDep2 readDerivedByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 ClearSubDep1Id,
		String Name )
	{
		final String S_ProcName = "BusModelRamClearSubDep2.readDerivedByUNameIdx";
		BusModelBuffClearSubDep2ByUNameIdxKey key = (BusModelBuffClearSubDep2ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryClearSubDep2().newByUNameIdxKey();

		key.setRequiredClearSubDep1Id( ClearSubDep1Id );
		key.setRequiredName( Name );
		IBusModelClearSubDep2 buff;
		if( dictByUNameIdx.containsKey( key ) ) {
			buff = dictByUNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelClearSubDep2 readDerivedByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "BusModelRamScope.readDerivedByIdIdx() ";
		IBusModelClearSubDep2 buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelClearSubDep2 readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamClearSubDep2.readRec";
		IBusModelClearSubDep2 buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IBusModelClearSubDep2.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelClearSubDep2 lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IBusModelClearSubDep2 buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IBusModelClearSubDep2.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelClearSubDep2[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "BusModelRamClearSubDep2.readAllRec";
		IBusModelClearSubDep2 buff;
		ArrayList<IBusModelClearSubDep2> filteredList = new ArrayList<IBusModelClearSubDep2>();
		IBusModelClearSubDep2[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelClearSubDep2.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IBusModelClearSubDep2[0] ) );
	}

	@Override
	public IBusModelClearSubDep2 readRecByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "BusModelRamScope.readRecByIdIdx() ";
		IBusModelClearSubDep2 buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == IBusModelScope.CLASS_CODE ) ) {
			return( (IBusModelClearSubDep2)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IBusModelClearSubDep2[] readRecByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TenantId )
	{
		final String S_ProcName = "BusModelRamScope.readRecByTenantIdx() ";
		IBusModelClearSubDep2 buff;
		ArrayList<IBusModelClearSubDep2> filteredList = new ArrayList<IBusModelClearSubDep2>();
		IBusModelClearSubDep2[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelScope.CLASS_CODE ) ) {
				filteredList.add( (IBusModelClearSubDep2)buff );
			}
		}
		return( filteredList.toArray( new IBusModelClearSubDep2[0] ) );
	}

	@Override
	public IBusModelClearSubDep2[] readRecByClearDepIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 RelationId )
	{
		final String S_ProcName = "BusModelRamClearDep.readRecByClearDepIdx() ";
		IBusModelClearSubDep2 buff;
		ArrayList<IBusModelClearSubDep2> filteredList = new ArrayList<IBusModelClearSubDep2>();
		IBusModelClearSubDep2[] buffList = readDerivedByClearDepIdx( Authorization,
			RelationId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelClearDep.CLASS_CODE ) ) {
				filteredList.add( (IBusModelClearSubDep2)buff );
			}
		}
		return( filteredList.toArray( new IBusModelClearSubDep2[0] ) );
	}

	@Override
	public IBusModelClearSubDep2[] readRecByDefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 DefSchemaId )
	{
		final String S_ProcName = "BusModelRamClearDep.readRecByDefSchemaIdx() ";
		IBusModelClearSubDep2 buff;
		ArrayList<IBusModelClearSubDep2> filteredList = new ArrayList<IBusModelClearSubDep2>();
		IBusModelClearSubDep2[] buffList = readDerivedByDefSchemaIdx( Authorization,
			DefSchemaId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelClearDep.CLASS_CODE ) ) {
				filteredList.add( (IBusModelClearSubDep2)buff );
			}
		}
		return( filteredList.toArray( new IBusModelClearSubDep2[0] ) );
	}

	@Override
	public IBusModelClearSubDep2[] readRecByClearSubDep1Idx( ISecureAuthorization Authorization,
		ICFKeyHash384 ClearSubDep1Id )
	{
		final String S_ProcName = "BusModelRamClearSubDep2.readRecByClearSubDep1Idx() ";
		IBusModelClearSubDep2 buff;
		ArrayList<IBusModelClearSubDep2> filteredList = new ArrayList<IBusModelClearSubDep2>();
		IBusModelClearSubDep2[] buffList = readDerivedByClearSubDep1Idx( Authorization,
			ClearSubDep1Id );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelClearSubDep2.CLASS_CODE ) ) {
				filteredList.add( (IBusModelClearSubDep2)buff );
			}
		}
		return( filteredList.toArray( new IBusModelClearSubDep2[0] ) );
	}

	@Override
	public IBusModelClearSubDep2 readRecByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 ClearSubDep1Id,
		String Name )
	{
		final String S_ProcName = "BusModelRamClearSubDep2.readRecByUNameIdx() ";
		IBusModelClearSubDep2 buff = readDerivedByUNameIdx( Authorization,
			ClearSubDep1Id,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IBusModelClearSubDep2.CLASS_CODE ) ) {
			return( (IBusModelClearSubDep2)buff );
		}
		else {
			return( null );
		}
	}

	public IBusModelClearSubDep2 updateClearSubDep2( ISecureAuthorization Authorization,
		IBusModelClearSubDep2 iBuff )
	{
		BusModelBuffClearSubDep2 Buff = (BusModelBuffClearSubDep2)(schema.getTableClearDep().updateClearDep( Authorization,	iBuff ));
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		BusModelBuffClearSubDep2 existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateClearSubDep2",
				"Existing record not found",
				"Existing record not found",
				"ClearSubDep2",
				"ClearSubDep2",
				pkey );
		}
		BusModelBuffClearSubDep2ByClearSubDep1IdxKey existingKeyClearSubDep1Idx = (BusModelBuffClearSubDep2ByClearSubDep1IdxKey)schema.getBusModelBuffFactory().getFactoryClearSubDep2().newByClearSubDep1IdxKey();
		existingKeyClearSubDep1Idx.setRequiredClearSubDep1Id( existing.getRequiredClearSubDep1Id() );

		BusModelBuffClearSubDep2ByClearSubDep1IdxKey newKeyClearSubDep1Idx = (BusModelBuffClearSubDep2ByClearSubDep1IdxKey)schema.getBusModelBuffFactory().getFactoryClearSubDep2().newByClearSubDep1IdxKey();
		newKeyClearSubDep1Idx.setRequiredClearSubDep1Id( Buff.getRequiredClearSubDep1Id() );

		BusModelBuffClearSubDep2ByUNameIdxKey existingKeyUNameIdx = (BusModelBuffClearSubDep2ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryClearSubDep2().newByUNameIdxKey();
		existingKeyUNameIdx.setRequiredClearSubDep1Id( existing.getRequiredClearSubDep1Id() );
		existingKeyUNameIdx.setRequiredName( existing.getRequiredName() );

		BusModelBuffClearSubDep2ByUNameIdxKey newKeyUNameIdx = (BusModelBuffClearSubDep2ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryClearSubDep2().newByUNameIdxKey();
		newKeyUNameIdx.setRequiredClearSubDep1Id( Buff.getRequiredClearSubDep1Id() );
		newKeyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyUNameIdx.equals( newKeyUNameIdx ) ) {
			if( dictByUNameIdx.containsKey( newKeyUNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateClearSubDep2",
					"ClearSubDep2UNameIdx",
					"ClearSubDep2UNameIdx",
					newKeyUNameIdx );
			}
		}

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableClearDep().readDerivedByIdIdx( Authorization,
						Buff.getRequiredId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateClearSubDep2",
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"ClearDep",
						"ClearDep",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableClearSubDep1().readDerivedByIdIdx( Authorization,
						Buff.getRequiredClearSubDep1Id() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateClearSubDep2",
						"Container",
						"Container",
						"ClearSubDep1",
						"ClearSubDep1",
						"ClearSubDep1",
						"ClearSubDep1",
						null );
				}
			}
		}

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, BusModelBuffClearSubDep2 > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByClearSubDep1Idx.get( existingKeyClearSubDep1Idx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByClearSubDep1Idx.containsKey( newKeyClearSubDep1Idx ) ) {
			subdict = dictByClearSubDep1Idx.get( newKeyClearSubDep1Idx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffClearSubDep2 >();
			dictByClearSubDep1Idx.put( newKeyClearSubDep1Idx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByUNameIdx.remove( existingKeyUNameIdx );
		dictByUNameIdx.put( newKeyUNameIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteClearSubDep2( ISecureAuthorization Authorization,
		IBusModelClearSubDep2 iBuff )
	{
		final String S_ProcName = "BusModelRamClearSubDep2Table.deleteClearSubDep2() ";
		BusModelBuffClearSubDep2 Buff = (BusModelBuffClearSubDep2)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		BusModelBuffClearSubDep2 existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteClearSubDep2",
				pkey );
		}
		// Short circuit self-referential code to prevent stack overflows
		Object arrCheckClearDep[] = schema.getTableClearSubDep3().readDerivedByClearSubDep2Idx( Authorization,
						existing.getRequiredId() );
		if( arrCheckClearDep.length > 0 ) {
			schema.getTableClearSubDep3().deleteClearSubDep3ByClearSubDep2Idx( Authorization,
						existing.getRequiredId() );
		}
		BusModelBuffClearSubDep2ByClearSubDep1IdxKey keyClearSubDep1Idx = (BusModelBuffClearSubDep2ByClearSubDep1IdxKey)schema.getBusModelBuffFactory().getFactoryClearSubDep2().newByClearSubDep1IdxKey();
		keyClearSubDep1Idx.setRequiredClearSubDep1Id( existing.getRequiredClearSubDep1Id() );

		BusModelBuffClearSubDep2ByUNameIdxKey keyUNameIdx = (BusModelBuffClearSubDep2ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryClearSubDep2().newByUNameIdxKey();
		keyUNameIdx.setRequiredClearSubDep1Id( existing.getRequiredClearSubDep1Id() );
		keyUNameIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, BusModelBuffClearSubDep2 > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByClearSubDep1Idx.get( keyClearSubDep1Idx );
		subdict.remove( pkey );

		dictByUNameIdx.remove( keyUNameIdx );

		schema.getTableClearDep().deleteClearDep( Authorization,
			Buff );
	}
	@Override
	public void deleteClearSubDep2ByClearSubDep1Idx( ISecureAuthorization Authorization,
		ICFKeyHash384 argClearSubDep1Id )
	{
		BusModelBuffClearSubDep2ByClearSubDep1IdxKey key = (BusModelBuffClearSubDep2ByClearSubDep1IdxKey)schema.getBusModelBuffFactory().getFactoryClearSubDep2().newByClearSubDep1IdxKey();
		key.setRequiredClearSubDep1Id( argClearSubDep1Id );
		deleteClearSubDep2ByClearSubDep1Idx( Authorization, key );
	}

	@Override
	public void deleteClearSubDep2ByClearSubDep1Idx( ISecureAuthorization Authorization,
		IBusModelClearSubDep2ByClearSubDep1IdxKey argKey )
	{
		BusModelBuffClearSubDep2 cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffClearSubDep2> matchSet = new LinkedList<BusModelBuffClearSubDep2>();
		Iterator<BusModelBuffClearSubDep2> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffClearSubDep2> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffClearSubDep2)(schema.getTableClearSubDep2().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteClearSubDep2( Authorization, cur );
		}
	}

	@Override
	public void deleteClearSubDep2ByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argClearSubDep1Id,
		String argName )
	{
		BusModelBuffClearSubDep2ByUNameIdxKey key = (BusModelBuffClearSubDep2ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryClearSubDep2().newByUNameIdxKey();
		key.setRequiredClearSubDep1Id( argClearSubDep1Id );
		key.setRequiredName( argName );
		deleteClearSubDep2ByUNameIdx( Authorization, key );
	}

	@Override
	public void deleteClearSubDep2ByUNameIdx( ISecureAuthorization Authorization,
		IBusModelClearSubDep2ByUNameIdxKey argKey )
	{
		BusModelBuffClearSubDep2 cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffClearSubDep2> matchSet = new LinkedList<BusModelBuffClearSubDep2>();
		Iterator<BusModelBuffClearSubDep2> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffClearSubDep2> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffClearSubDep2)(schema.getTableClearSubDep2().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteClearSubDep2( Authorization, cur );
		}
	}

	@Override
	public void deleteClearSubDep2ByClearDepIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argRelationId )
	{
		BusModelBuffClearDepByClearDepIdxKey key = (BusModelBuffClearDepByClearDepIdxKey)schema.getBusModelBuffFactory().getFactoryClearDep().newByClearDepIdxKey();
		key.setRequiredRelationId( argRelationId );
		deleteClearSubDep2ByClearDepIdx( Authorization, key );
	}

	@Override
	public void deleteClearSubDep2ByClearDepIdx( ISecureAuthorization Authorization,
		IBusModelClearDepByClearDepIdxKey argKey )
	{
		BusModelBuffClearSubDep2 cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffClearSubDep2> matchSet = new LinkedList<BusModelBuffClearSubDep2>();
		Iterator<BusModelBuffClearSubDep2> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffClearSubDep2> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffClearSubDep2)(schema.getTableClearSubDep2().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteClearSubDep2( Authorization, cur );
		}
	}

	@Override
	public void deleteClearSubDep2ByDefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argDefSchemaId )
	{
		BusModelBuffClearDepByDefSchemaIdxKey key = (BusModelBuffClearDepByDefSchemaIdxKey)schema.getBusModelBuffFactory().getFactoryClearDep().newByDefSchemaIdxKey();
		key.setOptionalDefSchemaId( argDefSchemaId );
		deleteClearSubDep2ByDefSchemaIdx( Authorization, key );
	}

	@Override
	public void deleteClearSubDep2ByDefSchemaIdx( ISecureAuthorization Authorization,
		IBusModelClearDepByDefSchemaIdxKey argKey )
	{
		BusModelBuffClearSubDep2 cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalDefSchemaId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffClearSubDep2> matchSet = new LinkedList<BusModelBuffClearSubDep2>();
		Iterator<BusModelBuffClearSubDep2> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffClearSubDep2> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffClearSubDep2)(schema.getTableClearSubDep2().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteClearSubDep2( Authorization, cur );
		}
	}

	@Override
	public void deleteClearSubDep2ByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		BusModelBuffClearSubDep2 cur;
		LinkedList<BusModelBuffClearSubDep2> matchSet = new LinkedList<BusModelBuffClearSubDep2>();
		Iterator<BusModelBuffClearSubDep2> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffClearSubDep2> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffClearSubDep2)(schema.getTableClearSubDep2().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteClearSubDep2( Authorization, cur );
		}
	}

	@Override
	public void deleteClearSubDep2ByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argTenantId )
	{
		BusModelBuffScopeByTenantIdxKey key = (BusModelBuffScopeByTenantIdxKey)schema.getBusModelBuffFactory().getFactoryScope().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteClearSubDep2ByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteClearSubDep2ByTenantIdx( ISecureAuthorization Authorization,
		IBusModelScopeByTenantIdxKey argKey )
	{
		BusModelBuffClearSubDep2 cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffClearSubDep2> matchSet = new LinkedList<BusModelBuffClearSubDep2>();
		Iterator<BusModelBuffClearSubDep2> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffClearSubDep2> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffClearSubDep2)(schema.getTableClearSubDep2().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteClearSubDep2( Authorization, cur );
		}
	}
}


// Description: Java 25 in-memory RAM DbIO implementation for PopTopDep.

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
 *	BusModelRamPopTopDepTable in-memory RAM DbIO implementation
 *	for PopTopDep.
 */
public class BusModelRamPopTopDepTable
	implements IBusModelPopTopDepTable
{
	private IBusModelSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				BusModelBuffPopTopDep > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				BusModelBuffPopTopDep >();
	private Map< BusModelBuffPopTopDepByContRelIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffPopTopDep >> dictByContRelIdx
		= new HashMap< BusModelBuffPopTopDepByContRelIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffPopTopDep >>();
	private Map< BusModelBuffPopTopDepByUNameIdxKey,
			BusModelBuffPopTopDep > dictByUNameIdx
		= new HashMap< BusModelBuffPopTopDepByUNameIdxKey,
			BusModelBuffPopTopDep >();

	public BusModelRamPopTopDepTable( IBusModelSchema argSchema ) {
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
	public IBusModelPopTopDep createPopTopDep( ISecureAuthorization Authorization,
		IBusModelPopTopDep iBuff )
	{
		final String S_ProcName = "createPopTopDep";
		
		BusModelBuffPopTopDep Buff = (BusModelBuffPopTopDep)(schema.getTablePopDep().createPopDep( Authorization,
			iBuff ));
		$implCommaIJavaOptAtomType$ pkey;
		pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		BusModelBuffPopTopDepByContRelIdxKey keyContRelIdx = (BusModelBuffPopTopDepByContRelIdxKey)schema.getBusModelBuffFactory().getFactoryPopTopDep().newByContRelIdxKey();
		keyContRelIdx.setRequiredContRelationId( Buff.getRequiredContRelationId() );

		BusModelBuffPopTopDepByUNameIdxKey keyUNameIdx = (BusModelBuffPopTopDepByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryPopTopDep().newByUNameIdxKey();
		keyUNameIdx.setRequiredContRelationId( Buff.getRequiredContRelationId() );
		keyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUNameIdx.containsKey( keyUNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"PopTopDepUNameIdx",
				"PopTopDepUNameIdx",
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
				if( null == schema.getTableRelation().readDerivedByIdIdx( Authorization,
						Buff.getRequiredContRelationId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"ContRelation",
						"ContRelation",
						"Relation",
						"Relation",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, BusModelBuffPopTopDep > subdictContRelIdx;
		if( dictByContRelIdx.containsKey( keyContRelIdx ) ) {
			subdictContRelIdx = dictByContRelIdx.get( keyContRelIdx );
		}
		else {
			subdictContRelIdx = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffPopTopDep >();
			dictByContRelIdx.put( keyContRelIdx, subdictContRelIdx );
		}
		subdictContRelIdx.put( pkey, Buff );

		dictByUNameIdx.put( keyUNameIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IBusModelPopTopDep.CLASS_CODE) {
				BusModelBuffPopTopDep retbuff = ((BusModelBuffPopTopDep)(schema.getBusModelBuffFactory().getFactoryPopTopDep().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IBusModelPopTopDep readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamPopTopDep.readDerived";
		IBusModelPopTopDep buff;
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
	public IBusModelPopTopDep lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamPopTopDep.lockDerived";
		IBusModelPopTopDep buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelPopTopDep[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "BusModelRamPopTopDep.readAllDerived";
		IBusModelPopTopDep[] retList = new IBusModelPopTopDep[ dictByPKey.values().size() ];
		Iterator< BusModelBuffPopTopDep > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IBusModelPopTopDep[] readDerivedByTenantIdx( ISecureAuthorization Authorization,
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
			ArrayList<IBusModelPopTopDep> filteredList = new ArrayList<IBusModelPopTopDep>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelPopTopDep ) ) {
					filteredList.add( (IBusModelPopTopDep)buff );
				}
			}
			return( filteredList.toArray( new IBusModelPopTopDep[0] ) );
		}
	}

	@Override
	public IBusModelPopTopDep[] readDerivedByRelationIdx( ISecureAuthorization Authorization,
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
			ArrayList<IBusModelPopTopDep> filteredList = new ArrayList<IBusModelPopTopDep>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelPopTopDep ) ) {
					filteredList.add( (IBusModelPopTopDep)buff );
				}
			}
			return( filteredList.toArray( new IBusModelPopTopDep[0] ) );
		}
	}

	@Override
	public IBusModelPopTopDep[] readDerivedByDefSchemaIdx( ISecureAuthorization Authorization,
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
			ArrayList<IBusModelPopTopDep> filteredList = new ArrayList<IBusModelPopTopDep>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelPopTopDep ) ) {
					filteredList.add( (IBusModelPopTopDep)buff );
				}
			}
			return( filteredList.toArray( new IBusModelPopTopDep[0] ) );
		}
	}

	@Override
	public IBusModelPopTopDep[] readDerivedByContRelIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 ContRelationId )
	{
		final String S_ProcName = "BusModelRamPopTopDep.readDerivedByContRelIdx";
		BusModelBuffPopTopDepByContRelIdxKey key = (BusModelBuffPopTopDepByContRelIdxKey)schema.getBusModelBuffFactory().getFactoryPopTopDep().newByContRelIdxKey();

		key.setRequiredContRelationId( ContRelationId );
		IBusModelPopTopDep[] recArray;
		if( dictByContRelIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffPopTopDep > subdictContRelIdx
				= dictByContRelIdx.get( key );
			recArray = new IBusModelPopTopDep[ subdictContRelIdx.size() ];
			Iterator< BusModelBuffPopTopDep > iter = subdictContRelIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffPopTopDep > subdictContRelIdx
				= new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffPopTopDep >();
			dictByContRelIdx.put( key, subdictContRelIdx );
			recArray = new IBusModelPopTopDep[0];
		}
		return( recArray );
	}

	@Override
	public IBusModelPopTopDep readDerivedByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 ContRelationId,
		String Name )
	{
		final String S_ProcName = "BusModelRamPopTopDep.readDerivedByUNameIdx";
		BusModelBuffPopTopDepByUNameIdxKey key = (BusModelBuffPopTopDepByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryPopTopDep().newByUNameIdxKey();

		key.setRequiredContRelationId( ContRelationId );
		key.setRequiredName( Name );
		IBusModelPopTopDep buff;
		if( dictByUNameIdx.containsKey( key ) ) {
			buff = dictByUNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelPopTopDep readDerivedByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "BusModelRamScope.readDerivedByIdIdx() ";
		IBusModelPopTopDep buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelPopTopDep readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamPopTopDep.readRec";
		IBusModelPopTopDep buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IBusModelPopTopDep.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelPopTopDep lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IBusModelPopTopDep buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IBusModelPopTopDep.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelPopTopDep[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "BusModelRamPopTopDep.readAllRec";
		IBusModelPopTopDep buff;
		ArrayList<IBusModelPopTopDep> filteredList = new ArrayList<IBusModelPopTopDep>();
		IBusModelPopTopDep[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelPopTopDep.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IBusModelPopTopDep[0] ) );
	}

	@Override
	public IBusModelPopTopDep readRecByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "BusModelRamScope.readRecByIdIdx() ";
		IBusModelPopTopDep buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == IBusModelScope.CLASS_CODE ) ) {
			return( (IBusModelPopTopDep)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IBusModelPopTopDep[] readRecByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TenantId )
	{
		final String S_ProcName = "BusModelRamScope.readRecByTenantIdx() ";
		IBusModelPopTopDep buff;
		ArrayList<IBusModelPopTopDep> filteredList = new ArrayList<IBusModelPopTopDep>();
		IBusModelPopTopDep[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelScope.CLASS_CODE ) ) {
				filteredList.add( (IBusModelPopTopDep)buff );
			}
		}
		return( filteredList.toArray( new IBusModelPopTopDep[0] ) );
	}

	@Override
	public IBusModelPopTopDep[] readRecByRelationIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 RelationId )
	{
		final String S_ProcName = "BusModelRamPopDep.readRecByRelationIdx() ";
		IBusModelPopTopDep buff;
		ArrayList<IBusModelPopTopDep> filteredList = new ArrayList<IBusModelPopTopDep>();
		IBusModelPopTopDep[] buffList = readDerivedByRelationIdx( Authorization,
			RelationId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelPopDep.CLASS_CODE ) ) {
				filteredList.add( (IBusModelPopTopDep)buff );
			}
		}
		return( filteredList.toArray( new IBusModelPopTopDep[0] ) );
	}

	@Override
	public IBusModelPopTopDep[] readRecByDefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 DefSchemaId )
	{
		final String S_ProcName = "BusModelRamPopDep.readRecByDefSchemaIdx() ";
		IBusModelPopTopDep buff;
		ArrayList<IBusModelPopTopDep> filteredList = new ArrayList<IBusModelPopTopDep>();
		IBusModelPopTopDep[] buffList = readDerivedByDefSchemaIdx( Authorization,
			DefSchemaId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelPopDep.CLASS_CODE ) ) {
				filteredList.add( (IBusModelPopTopDep)buff );
			}
		}
		return( filteredList.toArray( new IBusModelPopTopDep[0] ) );
	}

	@Override
	public IBusModelPopTopDep[] readRecByContRelIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 ContRelationId )
	{
		final String S_ProcName = "BusModelRamPopTopDep.readRecByContRelIdx() ";
		IBusModelPopTopDep buff;
		ArrayList<IBusModelPopTopDep> filteredList = new ArrayList<IBusModelPopTopDep>();
		IBusModelPopTopDep[] buffList = readDerivedByContRelIdx( Authorization,
			ContRelationId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelPopTopDep.CLASS_CODE ) ) {
				filteredList.add( (IBusModelPopTopDep)buff );
			}
		}
		return( filteredList.toArray( new IBusModelPopTopDep[0] ) );
	}

	@Override
	public IBusModelPopTopDep readRecByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 ContRelationId,
		String Name )
	{
		final String S_ProcName = "BusModelRamPopTopDep.readRecByUNameIdx() ";
		IBusModelPopTopDep buff = readDerivedByUNameIdx( Authorization,
			ContRelationId,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IBusModelPopTopDep.CLASS_CODE ) ) {
			return( (IBusModelPopTopDep)buff );
		}
		else {
			return( null );
		}
	}

	public IBusModelPopTopDep updatePopTopDep( ISecureAuthorization Authorization,
		IBusModelPopTopDep iBuff )
	{
		BusModelBuffPopTopDep Buff = (BusModelBuffPopTopDep)(schema.getTablePopDep().updatePopDep( Authorization,	iBuff ));
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		BusModelBuffPopTopDep existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updatePopTopDep",
				"Existing record not found",
				"Existing record not found",
				"PopTopDep",
				"PopTopDep",
				pkey );
		}
		BusModelBuffPopTopDepByContRelIdxKey existingKeyContRelIdx = (BusModelBuffPopTopDepByContRelIdxKey)schema.getBusModelBuffFactory().getFactoryPopTopDep().newByContRelIdxKey();
		existingKeyContRelIdx.setRequiredContRelationId( existing.getRequiredContRelationId() );

		BusModelBuffPopTopDepByContRelIdxKey newKeyContRelIdx = (BusModelBuffPopTopDepByContRelIdxKey)schema.getBusModelBuffFactory().getFactoryPopTopDep().newByContRelIdxKey();
		newKeyContRelIdx.setRequiredContRelationId( Buff.getRequiredContRelationId() );

		BusModelBuffPopTopDepByUNameIdxKey existingKeyUNameIdx = (BusModelBuffPopTopDepByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryPopTopDep().newByUNameIdxKey();
		existingKeyUNameIdx.setRequiredContRelationId( existing.getRequiredContRelationId() );
		existingKeyUNameIdx.setRequiredName( existing.getRequiredName() );

		BusModelBuffPopTopDepByUNameIdxKey newKeyUNameIdx = (BusModelBuffPopTopDepByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryPopTopDep().newByUNameIdxKey();
		newKeyUNameIdx.setRequiredContRelationId( Buff.getRequiredContRelationId() );
		newKeyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyUNameIdx.equals( newKeyUNameIdx ) ) {
			if( dictByUNameIdx.containsKey( newKeyUNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updatePopTopDep",
					"PopTopDepUNameIdx",
					"PopTopDepUNameIdx",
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
						"updatePopTopDep",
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
				if( null == schema.getTableRelation().readDerivedByIdIdx( Authorization,
						Buff.getRequiredContRelationId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updatePopTopDep",
						"Container",
						"Container",
						"ContRelation",
						"ContRelation",
						"Relation",
						"Relation",
						null );
				}
			}
		}

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, BusModelBuffPopTopDep > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByContRelIdx.get( existingKeyContRelIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByContRelIdx.containsKey( newKeyContRelIdx ) ) {
			subdict = dictByContRelIdx.get( newKeyContRelIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffPopTopDep >();
			dictByContRelIdx.put( newKeyContRelIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByUNameIdx.remove( existingKeyUNameIdx );
		dictByUNameIdx.put( newKeyUNameIdx, Buff );

		return(Buff);
	}

	@Override
	public void deletePopTopDep( ISecureAuthorization Authorization,
		IBusModelPopTopDep iBuff )
	{
		final String S_ProcName = "BusModelRamPopTopDepTable.deletePopTopDep() ";
		BusModelBuffPopTopDep Buff = (BusModelBuffPopTopDep)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		BusModelBuffPopTopDep existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deletePopTopDep",
				pkey );
		}
		// Short circuit self-referential code to prevent stack overflows
		Object arrCheckPopDep[] = schema.getTablePopSubDep1().readDerivedByPopTopDepIdx( Authorization,
						existing.getRequiredId() );
		if( arrCheckPopDep.length > 0 ) {
			schema.getTablePopSubDep1().deletePopSubDep1ByPopTopDepIdx( Authorization,
						existing.getRequiredId() );
		}
		BusModelBuffPopTopDepByContRelIdxKey keyContRelIdx = (BusModelBuffPopTopDepByContRelIdxKey)schema.getBusModelBuffFactory().getFactoryPopTopDep().newByContRelIdxKey();
		keyContRelIdx.setRequiredContRelationId( existing.getRequiredContRelationId() );

		BusModelBuffPopTopDepByUNameIdxKey keyUNameIdx = (BusModelBuffPopTopDepByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryPopTopDep().newByUNameIdxKey();
		keyUNameIdx.setRequiredContRelationId( existing.getRequiredContRelationId() );
		keyUNameIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, BusModelBuffPopTopDep > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByContRelIdx.get( keyContRelIdx );
		subdict.remove( pkey );

		dictByUNameIdx.remove( keyUNameIdx );

		schema.getTablePopDep().deletePopDep( Authorization,
			Buff );
	}
	@Override
	public void deletePopTopDepByContRelIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argContRelationId )
	{
		BusModelBuffPopTopDepByContRelIdxKey key = (BusModelBuffPopTopDepByContRelIdxKey)schema.getBusModelBuffFactory().getFactoryPopTopDep().newByContRelIdxKey();
		key.setRequiredContRelationId( argContRelationId );
		deletePopTopDepByContRelIdx( Authorization, key );
	}

	@Override
	public void deletePopTopDepByContRelIdx( ISecureAuthorization Authorization,
		IBusModelPopTopDepByContRelIdxKey argKey )
	{
		BusModelBuffPopTopDep cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffPopTopDep> matchSet = new LinkedList<BusModelBuffPopTopDep>();
		Iterator<BusModelBuffPopTopDep> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffPopTopDep> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffPopTopDep)(schema.getTablePopTopDep().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deletePopTopDep( Authorization, cur );
		}
	}

	@Override
	public void deletePopTopDepByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argContRelationId,
		String argName )
	{
		BusModelBuffPopTopDepByUNameIdxKey key = (BusModelBuffPopTopDepByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryPopTopDep().newByUNameIdxKey();
		key.setRequiredContRelationId( argContRelationId );
		key.setRequiredName( argName );
		deletePopTopDepByUNameIdx( Authorization, key );
	}

	@Override
	public void deletePopTopDepByUNameIdx( ISecureAuthorization Authorization,
		IBusModelPopTopDepByUNameIdxKey argKey )
	{
		BusModelBuffPopTopDep cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffPopTopDep> matchSet = new LinkedList<BusModelBuffPopTopDep>();
		Iterator<BusModelBuffPopTopDep> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffPopTopDep> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffPopTopDep)(schema.getTablePopTopDep().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deletePopTopDep( Authorization, cur );
		}
	}

	@Override
	public void deletePopTopDepByRelationIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argRelationId )
	{
		BusModelBuffPopDepByRelationIdxKey key = (BusModelBuffPopDepByRelationIdxKey)schema.getBusModelBuffFactory().getFactoryPopDep().newByRelationIdxKey();
		key.setRequiredRelationId( argRelationId );
		deletePopTopDepByRelationIdx( Authorization, key );
	}

	@Override
	public void deletePopTopDepByRelationIdx( ISecureAuthorization Authorization,
		IBusModelPopDepByRelationIdxKey argKey )
	{
		BusModelBuffPopTopDep cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffPopTopDep> matchSet = new LinkedList<BusModelBuffPopTopDep>();
		Iterator<BusModelBuffPopTopDep> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffPopTopDep> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffPopTopDep)(schema.getTablePopTopDep().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deletePopTopDep( Authorization, cur );
		}
	}

	@Override
	public void deletePopTopDepByDefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argDefSchemaId )
	{
		BusModelBuffPopDepByDefSchemaIdxKey key = (BusModelBuffPopDepByDefSchemaIdxKey)schema.getBusModelBuffFactory().getFactoryPopDep().newByDefSchemaIdxKey();
		key.setOptionalDefSchemaId( argDefSchemaId );
		deletePopTopDepByDefSchemaIdx( Authorization, key );
	}

	@Override
	public void deletePopTopDepByDefSchemaIdx( ISecureAuthorization Authorization,
		IBusModelPopDepByDefSchemaIdxKey argKey )
	{
		BusModelBuffPopTopDep cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalDefSchemaId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffPopTopDep> matchSet = new LinkedList<BusModelBuffPopTopDep>();
		Iterator<BusModelBuffPopTopDep> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffPopTopDep> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffPopTopDep)(schema.getTablePopTopDep().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deletePopTopDep( Authorization, cur );
		}
	}

	@Override
	public void deletePopTopDepByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		BusModelBuffPopTopDep cur;
		LinkedList<BusModelBuffPopTopDep> matchSet = new LinkedList<BusModelBuffPopTopDep>();
		Iterator<BusModelBuffPopTopDep> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffPopTopDep> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffPopTopDep)(schema.getTablePopTopDep().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deletePopTopDep( Authorization, cur );
		}
	}

	@Override
	public void deletePopTopDepByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argTenantId )
	{
		BusModelBuffScopeByTenantIdxKey key = (BusModelBuffScopeByTenantIdxKey)schema.getBusModelBuffFactory().getFactoryScope().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deletePopTopDepByTenantIdx( Authorization, key );
	}

	@Override
	public void deletePopTopDepByTenantIdx( ISecureAuthorization Authorization,
		IBusModelScopeByTenantIdxKey argKey )
	{
		BusModelBuffPopTopDep cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffPopTopDep> matchSet = new LinkedList<BusModelBuffPopTopDep>();
		Iterator<BusModelBuffPopTopDep> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffPopTopDep> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffPopTopDep)(schema.getTablePopTopDep().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deletePopTopDep( Authorization, cur );
		}
	}
}

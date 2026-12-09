
// Description: Java 25 in-memory RAM DbIO implementation for PopSubDep1.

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
 *	BusModelRamPopSubDep1Table in-memory RAM DbIO implementation
 *	for PopSubDep1.
 */
public class BusModelRamPopSubDep1Table
	implements IBusModelPopSubDep1Table
{
	private IBusModelSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				BusModelBuffPopSubDep1 > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				BusModelBuffPopSubDep1 >();
	private Map< BusModelBuffPopSubDep1ByPopTopDepIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffPopSubDep1 >> dictByPopTopDepIdx
		= new HashMap< BusModelBuffPopSubDep1ByPopTopDepIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffPopSubDep1 >>();
	private Map< BusModelBuffPopSubDep1ByUNameIdxKey,
			BusModelBuffPopSubDep1 > dictByUNameIdx
		= new HashMap< BusModelBuffPopSubDep1ByUNameIdxKey,
			BusModelBuffPopSubDep1 >();

	public BusModelRamPopSubDep1Table( IBusModelSchema argSchema ) {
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
	public IBusModelPopSubDep1 createPopSubDep1( ISecureAuthorization Authorization,
		IBusModelPopSubDep1 iBuff )
	{
		final String S_ProcName = "createPopSubDep1";
		
		BusModelBuffPopSubDep1 Buff = (BusModelBuffPopSubDep1)(schema.getTablePopDep().createPopDep( Authorization,
			iBuff ));
		$implCommaIJavaOptAtomType$ pkey;
		pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		BusModelBuffPopSubDep1ByPopTopDepIdxKey keyPopTopDepIdx = (BusModelBuffPopSubDep1ByPopTopDepIdxKey)schema.getBusModelBuffFactory().getFactoryPopSubDep1().newByPopTopDepIdxKey();
		keyPopTopDepIdx.setRequiredPopTopDepId( Buff.getRequiredPopTopDepId() );

		BusModelBuffPopSubDep1ByUNameIdxKey keyUNameIdx = (BusModelBuffPopSubDep1ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryPopSubDep1().newByUNameIdxKey();
		keyUNameIdx.setRequiredPopTopDepId( Buff.getRequiredPopTopDepId() );
		keyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUNameIdx.containsKey( keyUNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"PopSubDep1UNameIdx",
				"PopSubDep1UNameIdx",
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
				if( null == schema.getTablePopTopDep().readDerivedByIdIdx( Authorization,
						Buff.getRequiredPopTopDepId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"PopTopDep",
						"PopTopDep",
						"PopTopDep",
						"PopTopDep",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, BusModelBuffPopSubDep1 > subdictPopTopDepIdx;
		if( dictByPopTopDepIdx.containsKey( keyPopTopDepIdx ) ) {
			subdictPopTopDepIdx = dictByPopTopDepIdx.get( keyPopTopDepIdx );
		}
		else {
			subdictPopTopDepIdx = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffPopSubDep1 >();
			dictByPopTopDepIdx.put( keyPopTopDepIdx, subdictPopTopDepIdx );
		}
		subdictPopTopDepIdx.put( pkey, Buff );

		dictByUNameIdx.put( keyUNameIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IBusModelPopSubDep1.CLASS_CODE) {
				BusModelBuffPopSubDep1 retbuff = ((BusModelBuffPopSubDep1)(schema.getBusModelBuffFactory().getFactoryPopSubDep1().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IBusModelPopSubDep1 readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamPopSubDep1.readDerived";
		IBusModelPopSubDep1 buff;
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
	public IBusModelPopSubDep1 lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamPopSubDep1.lockDerived";
		IBusModelPopSubDep1 buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelPopSubDep1[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "BusModelRamPopSubDep1.readAllDerived";
		IBusModelPopSubDep1[] retList = new IBusModelPopSubDep1[ dictByPKey.values().size() ];
		Iterator< BusModelBuffPopSubDep1 > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IBusModelPopSubDep1[] readDerivedByTenantIdx( ISecureAuthorization Authorization,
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
			ArrayList<IBusModelPopSubDep1> filteredList = new ArrayList<IBusModelPopSubDep1>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelPopSubDep1 ) ) {
					filteredList.add( (IBusModelPopSubDep1)buff );
				}
			}
			return( filteredList.toArray( new IBusModelPopSubDep1[0] ) );
		}
	}

	@Override
	public IBusModelPopSubDep1[] readDerivedByRelationIdx( ISecureAuthorization Authorization,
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
			ArrayList<IBusModelPopSubDep1> filteredList = new ArrayList<IBusModelPopSubDep1>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelPopSubDep1 ) ) {
					filteredList.add( (IBusModelPopSubDep1)buff );
				}
			}
			return( filteredList.toArray( new IBusModelPopSubDep1[0] ) );
		}
	}

	@Override
	public IBusModelPopSubDep1[] readDerivedByDefSchemaIdx( ISecureAuthorization Authorization,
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
			ArrayList<IBusModelPopSubDep1> filteredList = new ArrayList<IBusModelPopSubDep1>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelPopSubDep1 ) ) {
					filteredList.add( (IBusModelPopSubDep1)buff );
				}
			}
			return( filteredList.toArray( new IBusModelPopSubDep1[0] ) );
		}
	}

	@Override
	public IBusModelPopSubDep1[] readDerivedByPopTopDepIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 PopTopDepId )
	{
		final String S_ProcName = "BusModelRamPopSubDep1.readDerivedByPopTopDepIdx";
		BusModelBuffPopSubDep1ByPopTopDepIdxKey key = (BusModelBuffPopSubDep1ByPopTopDepIdxKey)schema.getBusModelBuffFactory().getFactoryPopSubDep1().newByPopTopDepIdxKey();

		key.setRequiredPopTopDepId( PopTopDepId );
		IBusModelPopSubDep1[] recArray;
		if( dictByPopTopDepIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffPopSubDep1 > subdictPopTopDepIdx
				= dictByPopTopDepIdx.get( key );
			recArray = new IBusModelPopSubDep1[ subdictPopTopDepIdx.size() ];
			Iterator< BusModelBuffPopSubDep1 > iter = subdictPopTopDepIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffPopSubDep1 > subdictPopTopDepIdx
				= new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffPopSubDep1 >();
			dictByPopTopDepIdx.put( key, subdictPopTopDepIdx );
			recArray = new IBusModelPopSubDep1[0];
		}
		return( recArray );
	}

	@Override
	public IBusModelPopSubDep1 readDerivedByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 PopTopDepId,
		String Name )
	{
		final String S_ProcName = "BusModelRamPopSubDep1.readDerivedByUNameIdx";
		BusModelBuffPopSubDep1ByUNameIdxKey key = (BusModelBuffPopSubDep1ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryPopSubDep1().newByUNameIdxKey();

		key.setRequiredPopTopDepId( PopTopDepId );
		key.setRequiredName( Name );
		IBusModelPopSubDep1 buff;
		if( dictByUNameIdx.containsKey( key ) ) {
			buff = dictByUNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelPopSubDep1 readDerivedByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "BusModelRamScope.readDerivedByIdIdx() ";
		IBusModelPopSubDep1 buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelPopSubDep1 readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamPopSubDep1.readRec";
		IBusModelPopSubDep1 buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IBusModelPopSubDep1.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelPopSubDep1 lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IBusModelPopSubDep1 buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IBusModelPopSubDep1.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelPopSubDep1[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "BusModelRamPopSubDep1.readAllRec";
		IBusModelPopSubDep1 buff;
		ArrayList<IBusModelPopSubDep1> filteredList = new ArrayList<IBusModelPopSubDep1>();
		IBusModelPopSubDep1[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelPopSubDep1.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IBusModelPopSubDep1[0] ) );
	}

	@Override
	public IBusModelPopSubDep1 readRecByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "BusModelRamScope.readRecByIdIdx() ";
		IBusModelPopSubDep1 buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == IBusModelScope.CLASS_CODE ) ) {
			return( (IBusModelPopSubDep1)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IBusModelPopSubDep1[] readRecByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TenantId )
	{
		final String S_ProcName = "BusModelRamScope.readRecByTenantIdx() ";
		IBusModelPopSubDep1 buff;
		ArrayList<IBusModelPopSubDep1> filteredList = new ArrayList<IBusModelPopSubDep1>();
		IBusModelPopSubDep1[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelScope.CLASS_CODE ) ) {
				filteredList.add( (IBusModelPopSubDep1)buff );
			}
		}
		return( filteredList.toArray( new IBusModelPopSubDep1[0] ) );
	}

	@Override
	public IBusModelPopSubDep1[] readRecByRelationIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 RelationId )
	{
		final String S_ProcName = "BusModelRamPopDep.readRecByRelationIdx() ";
		IBusModelPopSubDep1 buff;
		ArrayList<IBusModelPopSubDep1> filteredList = new ArrayList<IBusModelPopSubDep1>();
		IBusModelPopSubDep1[] buffList = readDerivedByRelationIdx( Authorization,
			RelationId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelPopDep.CLASS_CODE ) ) {
				filteredList.add( (IBusModelPopSubDep1)buff );
			}
		}
		return( filteredList.toArray( new IBusModelPopSubDep1[0] ) );
	}

	@Override
	public IBusModelPopSubDep1[] readRecByDefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 DefSchemaId )
	{
		final String S_ProcName = "BusModelRamPopDep.readRecByDefSchemaIdx() ";
		IBusModelPopSubDep1 buff;
		ArrayList<IBusModelPopSubDep1> filteredList = new ArrayList<IBusModelPopSubDep1>();
		IBusModelPopSubDep1[] buffList = readDerivedByDefSchemaIdx( Authorization,
			DefSchemaId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelPopDep.CLASS_CODE ) ) {
				filteredList.add( (IBusModelPopSubDep1)buff );
			}
		}
		return( filteredList.toArray( new IBusModelPopSubDep1[0] ) );
	}

	@Override
	public IBusModelPopSubDep1[] readRecByPopTopDepIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 PopTopDepId )
	{
		final String S_ProcName = "BusModelRamPopSubDep1.readRecByPopTopDepIdx() ";
		IBusModelPopSubDep1 buff;
		ArrayList<IBusModelPopSubDep1> filteredList = new ArrayList<IBusModelPopSubDep1>();
		IBusModelPopSubDep1[] buffList = readDerivedByPopTopDepIdx( Authorization,
			PopTopDepId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelPopSubDep1.CLASS_CODE ) ) {
				filteredList.add( (IBusModelPopSubDep1)buff );
			}
		}
		return( filteredList.toArray( new IBusModelPopSubDep1[0] ) );
	}

	@Override
	public IBusModelPopSubDep1 readRecByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 PopTopDepId,
		String Name )
	{
		final String S_ProcName = "BusModelRamPopSubDep1.readRecByUNameIdx() ";
		IBusModelPopSubDep1 buff = readDerivedByUNameIdx( Authorization,
			PopTopDepId,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IBusModelPopSubDep1.CLASS_CODE ) ) {
			return( (IBusModelPopSubDep1)buff );
		}
		else {
			return( null );
		}
	}

	public IBusModelPopSubDep1 updatePopSubDep1( ISecureAuthorization Authorization,
		IBusModelPopSubDep1 iBuff )
	{
		BusModelBuffPopSubDep1 Buff = (BusModelBuffPopSubDep1)(schema.getTablePopDep().updatePopDep( Authorization,	iBuff ));
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		BusModelBuffPopSubDep1 existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updatePopSubDep1",
				"Existing record not found",
				"Existing record not found",
				"PopSubDep1",
				"PopSubDep1",
				pkey );
		}
		BusModelBuffPopSubDep1ByPopTopDepIdxKey existingKeyPopTopDepIdx = (BusModelBuffPopSubDep1ByPopTopDepIdxKey)schema.getBusModelBuffFactory().getFactoryPopSubDep1().newByPopTopDepIdxKey();
		existingKeyPopTopDepIdx.setRequiredPopTopDepId( existing.getRequiredPopTopDepId() );

		BusModelBuffPopSubDep1ByPopTopDepIdxKey newKeyPopTopDepIdx = (BusModelBuffPopSubDep1ByPopTopDepIdxKey)schema.getBusModelBuffFactory().getFactoryPopSubDep1().newByPopTopDepIdxKey();
		newKeyPopTopDepIdx.setRequiredPopTopDepId( Buff.getRequiredPopTopDepId() );

		BusModelBuffPopSubDep1ByUNameIdxKey existingKeyUNameIdx = (BusModelBuffPopSubDep1ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryPopSubDep1().newByUNameIdxKey();
		existingKeyUNameIdx.setRequiredPopTopDepId( existing.getRequiredPopTopDepId() );
		existingKeyUNameIdx.setRequiredName( existing.getRequiredName() );

		BusModelBuffPopSubDep1ByUNameIdxKey newKeyUNameIdx = (BusModelBuffPopSubDep1ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryPopSubDep1().newByUNameIdxKey();
		newKeyUNameIdx.setRequiredPopTopDepId( Buff.getRequiredPopTopDepId() );
		newKeyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyUNameIdx.equals( newKeyUNameIdx ) ) {
			if( dictByUNameIdx.containsKey( newKeyUNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updatePopSubDep1",
					"PopSubDep1UNameIdx",
					"PopSubDep1UNameIdx",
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
						"updatePopSubDep1",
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
				if( null == schema.getTablePopTopDep().readDerivedByIdIdx( Authorization,
						Buff.getRequiredPopTopDepId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updatePopSubDep1",
						"Container",
						"Container",
						"PopTopDep",
						"PopTopDep",
						"PopTopDep",
						"PopTopDep",
						null );
				}
			}
		}

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, BusModelBuffPopSubDep1 > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByPopTopDepIdx.get( existingKeyPopTopDepIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByPopTopDepIdx.containsKey( newKeyPopTopDepIdx ) ) {
			subdict = dictByPopTopDepIdx.get( newKeyPopTopDepIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffPopSubDep1 >();
			dictByPopTopDepIdx.put( newKeyPopTopDepIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByUNameIdx.remove( existingKeyUNameIdx );
		dictByUNameIdx.put( newKeyUNameIdx, Buff );

		return(Buff);
	}

	@Override
	public void deletePopSubDep1( ISecureAuthorization Authorization,
		IBusModelPopSubDep1 iBuff )
	{
		final String S_ProcName = "BusModelRamPopSubDep1Table.deletePopSubDep1() ";
		BusModelBuffPopSubDep1 Buff = (BusModelBuffPopSubDep1)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		BusModelBuffPopSubDep1 existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deletePopSubDep1",
				pkey );
		}
		// Short circuit self-referential code to prevent stack overflows
		Object arrCheckPopDep[] = schema.getTablePopSubDep2().readDerivedByPopSubDep1Idx( Authorization,
						existing.getRequiredId() );
		if( arrCheckPopDep.length > 0 ) {
			schema.getTablePopSubDep2().deletePopSubDep2ByPopSubDep1Idx( Authorization,
						existing.getRequiredId() );
		}
		BusModelBuffPopSubDep1ByPopTopDepIdxKey keyPopTopDepIdx = (BusModelBuffPopSubDep1ByPopTopDepIdxKey)schema.getBusModelBuffFactory().getFactoryPopSubDep1().newByPopTopDepIdxKey();
		keyPopTopDepIdx.setRequiredPopTopDepId( existing.getRequiredPopTopDepId() );

		BusModelBuffPopSubDep1ByUNameIdxKey keyUNameIdx = (BusModelBuffPopSubDep1ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryPopSubDep1().newByUNameIdxKey();
		keyUNameIdx.setRequiredPopTopDepId( existing.getRequiredPopTopDepId() );
		keyUNameIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, BusModelBuffPopSubDep1 > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByPopTopDepIdx.get( keyPopTopDepIdx );
		subdict.remove( pkey );

		dictByUNameIdx.remove( keyUNameIdx );

		schema.getTablePopDep().deletePopDep( Authorization,
			Buff );
	}
	@Override
	public void deletePopSubDep1ByPopTopDepIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argPopTopDepId )
	{
		BusModelBuffPopSubDep1ByPopTopDepIdxKey key = (BusModelBuffPopSubDep1ByPopTopDepIdxKey)schema.getBusModelBuffFactory().getFactoryPopSubDep1().newByPopTopDepIdxKey();
		key.setRequiredPopTopDepId( argPopTopDepId );
		deletePopSubDep1ByPopTopDepIdx( Authorization, key );
	}

	@Override
	public void deletePopSubDep1ByPopTopDepIdx( ISecureAuthorization Authorization,
		IBusModelPopSubDep1ByPopTopDepIdxKey argKey )
	{
		BusModelBuffPopSubDep1 cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffPopSubDep1> matchSet = new LinkedList<BusModelBuffPopSubDep1>();
		Iterator<BusModelBuffPopSubDep1> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffPopSubDep1> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffPopSubDep1)(schema.getTablePopSubDep1().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deletePopSubDep1( Authorization, cur );
		}
	}

	@Override
	public void deletePopSubDep1ByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argPopTopDepId,
		String argName )
	{
		BusModelBuffPopSubDep1ByUNameIdxKey key = (BusModelBuffPopSubDep1ByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryPopSubDep1().newByUNameIdxKey();
		key.setRequiredPopTopDepId( argPopTopDepId );
		key.setRequiredName( argName );
		deletePopSubDep1ByUNameIdx( Authorization, key );
	}

	@Override
	public void deletePopSubDep1ByUNameIdx( ISecureAuthorization Authorization,
		IBusModelPopSubDep1ByUNameIdxKey argKey )
	{
		BusModelBuffPopSubDep1 cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffPopSubDep1> matchSet = new LinkedList<BusModelBuffPopSubDep1>();
		Iterator<BusModelBuffPopSubDep1> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffPopSubDep1> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffPopSubDep1)(schema.getTablePopSubDep1().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deletePopSubDep1( Authorization, cur );
		}
	}

	@Override
	public void deletePopSubDep1ByRelationIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argRelationId )
	{
		BusModelBuffPopDepByRelationIdxKey key = (BusModelBuffPopDepByRelationIdxKey)schema.getBusModelBuffFactory().getFactoryPopDep().newByRelationIdxKey();
		key.setRequiredRelationId( argRelationId );
		deletePopSubDep1ByRelationIdx( Authorization, key );
	}

	@Override
	public void deletePopSubDep1ByRelationIdx( ISecureAuthorization Authorization,
		IBusModelPopDepByRelationIdxKey argKey )
	{
		BusModelBuffPopSubDep1 cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffPopSubDep1> matchSet = new LinkedList<BusModelBuffPopSubDep1>();
		Iterator<BusModelBuffPopSubDep1> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffPopSubDep1> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffPopSubDep1)(schema.getTablePopSubDep1().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deletePopSubDep1( Authorization, cur );
		}
	}

	@Override
	public void deletePopSubDep1ByDefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argDefSchemaId )
	{
		BusModelBuffPopDepByDefSchemaIdxKey key = (BusModelBuffPopDepByDefSchemaIdxKey)schema.getBusModelBuffFactory().getFactoryPopDep().newByDefSchemaIdxKey();
		key.setOptionalDefSchemaId( argDefSchemaId );
		deletePopSubDep1ByDefSchemaIdx( Authorization, key );
	}

	@Override
	public void deletePopSubDep1ByDefSchemaIdx( ISecureAuthorization Authorization,
		IBusModelPopDepByDefSchemaIdxKey argKey )
	{
		BusModelBuffPopSubDep1 cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalDefSchemaId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffPopSubDep1> matchSet = new LinkedList<BusModelBuffPopSubDep1>();
		Iterator<BusModelBuffPopSubDep1> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffPopSubDep1> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffPopSubDep1)(schema.getTablePopSubDep1().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deletePopSubDep1( Authorization, cur );
		}
	}

	@Override
	public void deletePopSubDep1ByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		BusModelBuffPopSubDep1 cur;
		LinkedList<BusModelBuffPopSubDep1> matchSet = new LinkedList<BusModelBuffPopSubDep1>();
		Iterator<BusModelBuffPopSubDep1> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffPopSubDep1> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffPopSubDep1)(schema.getTablePopSubDep1().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deletePopSubDep1( Authorization, cur );
		}
	}

	@Override
	public void deletePopSubDep1ByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argTenantId )
	{
		BusModelBuffScopeByTenantIdxKey key = (BusModelBuffScopeByTenantIdxKey)schema.getBusModelBuffFactory().getFactoryScope().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deletePopSubDep1ByTenantIdx( Authorization, key );
	}

	@Override
	public void deletePopSubDep1ByTenantIdx( ISecureAuthorization Authorization,
		IBusModelScopeByTenantIdxKey argKey )
	{
		BusModelBuffPopSubDep1 cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffPopSubDep1> matchSet = new LinkedList<BusModelBuffPopSubDep1>();
		Iterator<BusModelBuffPopSubDep1> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffPopSubDep1> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffPopSubDep1)(schema.getTablePopSubDep1().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deletePopSubDep1( Authorization, cur );
		}
	}
}

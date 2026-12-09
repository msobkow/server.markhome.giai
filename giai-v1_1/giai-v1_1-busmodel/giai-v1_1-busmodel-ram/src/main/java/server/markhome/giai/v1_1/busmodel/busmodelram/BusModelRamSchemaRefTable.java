
// Description: Java 25 in-memory RAM DbIO implementation for SchemaRef.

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
 *	BusModelRamSchemaRefTable in-memory RAM DbIO implementation
 *	for SchemaRef.
 */
public class BusModelRamSchemaRefTable
	implements IBusModelSchemaRefTable
{
	private IBusModelSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				BusModelBuffSchemaRef > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				BusModelBuffSchemaRef >();
	private Map< BusModelBuffSchemaRefBySchemaIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffSchemaRef >> dictBySchemaIdx
		= new HashMap< BusModelBuffSchemaRefBySchemaIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffSchemaRef >>();
	private Map< BusModelBuffSchemaRefByUNameIdxKey,
			BusModelBuffSchemaRef > dictByUNameIdx
		= new HashMap< BusModelBuffSchemaRefByUNameIdxKey,
			BusModelBuffSchemaRef >();
	private Map< BusModelBuffSchemaRefByRefSchemaIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffSchemaRef >> dictByRefSchemaIdx
		= new HashMap< BusModelBuffSchemaRefByRefSchemaIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffSchemaRef >>();
	private Map< BusModelBuffSchemaRefByPrevIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffSchemaRef >> dictByPrevIdx
		= new HashMap< BusModelBuffSchemaRefByPrevIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffSchemaRef >>();
	private Map< BusModelBuffSchemaRefByNextIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffSchemaRef >> dictByNextIdx
		= new HashMap< BusModelBuffSchemaRefByNextIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffSchemaRef >>();

	public BusModelRamSchemaRefTable( IBusModelSchema argSchema ) {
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
	public IBusModelSchemaRef createSchemaRef( ISecureAuthorization Authorization,
		IBusModelSchemaRef iBuff )
	{
		final String S_ProcName = "createSchemaRef";
		
		BusModelBuffSchemaRef Buff = (BusModelBuffSchemaRef)(schema.getTableScope().createScope( Authorization,
			iBuff ));
		IBusModelSchemaRef tail = null;
		if( Buff.getClassCode() == IBusModelSchemaRef.CLASS_CODE ) {
			IBusModelSchemaRef[] siblings = schema.getTableSchemaRef().readDerivedBySchemaIdx( Authorization,
				Buff.getRequiredSchemaId() );
			for( int idx = 0; ( tail == null ) && ( idx < siblings.length ); idx ++ ) {
				if( ( siblings[idx].getOptionalNextId() == null ) )
				{
					tail = siblings[idx];
				}
			}
			if( tail != null ) {
				Buff.setOptionalLookupPrev(tail.getRequiredId());
			}
			else {
				Buff.setOptionalLookupPrev((ICFKeyHash384)null);
			}
		}
		$implCommaIJavaOptAtomType$ pkey;
		pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		BusModelBuffSchemaRefBySchemaIdxKey keySchemaIdx = (BusModelBuffSchemaRefBySchemaIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newBySchemaIdxKey();
		keySchemaIdx.setRequiredSchemaId( Buff.getRequiredSchemaId() );

		BusModelBuffSchemaRefByUNameIdxKey keyUNameIdx = (BusModelBuffSchemaRefByUNameIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newByUNameIdxKey();
		keyUNameIdx.setRequiredSchemaId( Buff.getRequiredSchemaId() );
		keyUNameIdx.setRequiredName( Buff.getRequiredName() );

		BusModelBuffSchemaRefByRefSchemaIdxKey keyRefSchemaIdx = (BusModelBuffSchemaRefByRefSchemaIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newByRefSchemaIdxKey();
		keyRefSchemaIdx.setOptionalRefSchemaId( Buff.getOptionalRefSchemaId() );

		BusModelBuffSchemaRefByPrevIdxKey keyPrevIdx = (BusModelBuffSchemaRefByPrevIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newByPrevIdxKey();
		keyPrevIdx.setOptionalPrevId( Buff.getOptionalPrevId() );

		BusModelBuffSchemaRefByNextIdxKey keyNextIdx = (BusModelBuffSchemaRefByNextIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newByNextIdxKey();
		keyNextIdx.setOptionalNextId( Buff.getOptionalNextId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUNameIdx.containsKey( keyUNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"SchemaRefUNameIdx",
				"SchemaRefUNameIdx",
				keyUNameIdx );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableScope().readDerivedByIdIdx( Authorization,
						Buff.getRequiredId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"Scope",
						"Scope",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableSchemaDef().readDerivedByIdIdx( Authorization,
						Buff.getRequiredSchemaId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"Schema",
						"Schema",
						"SchemaDef",
						"SchemaDef",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef > subdictSchemaIdx;
		if( dictBySchemaIdx.containsKey( keySchemaIdx ) ) {
			subdictSchemaIdx = dictBySchemaIdx.get( keySchemaIdx );
		}
		else {
			subdictSchemaIdx = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef >();
			dictBySchemaIdx.put( keySchemaIdx, subdictSchemaIdx );
		}
		subdictSchemaIdx.put( pkey, Buff );

		dictByUNameIdx.put( keyUNameIdx, Buff );

		Map< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef > subdictRefSchemaIdx;
		if( dictByRefSchemaIdx.containsKey( keyRefSchemaIdx ) ) {
			subdictRefSchemaIdx = dictByRefSchemaIdx.get( keyRefSchemaIdx );
		}
		else {
			subdictRefSchemaIdx = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef >();
			dictByRefSchemaIdx.put( keyRefSchemaIdx, subdictRefSchemaIdx );
		}
		subdictRefSchemaIdx.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef > subdictPrevIdx;
		if( dictByPrevIdx.containsKey( keyPrevIdx ) ) {
			subdictPrevIdx = dictByPrevIdx.get( keyPrevIdx );
		}
		else {
			subdictPrevIdx = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef >();
			dictByPrevIdx.put( keyPrevIdx, subdictPrevIdx );
		}
		subdictPrevIdx.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef > subdictNextIdx;
		if( dictByNextIdx.containsKey( keyNextIdx ) ) {
			subdictNextIdx = dictByNextIdx.get( keyNextIdx );
		}
		else {
			subdictNextIdx = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef >();
			dictByNextIdx.put( keyNextIdx, subdictNextIdx );
		}
		subdictNextIdx.put( pkey, Buff );

		if( tail != null ) {
			int tailClassCode = tail.getClassCode();
			if( tailClassCode == IBusModelSchemaRef.CLASS_CODE ) {
				IBusModelSchemaRef tailEdit = schema.getBusModelBuffFactory().getFactorySchemaRef().newRec();
				tailEdit.set( (IBusModelSchemaRef)tail );
				tailEdit.setOptionalLookupNext(Buff.getRequiredId());
				schema.getTableSchemaRef().updateSchemaRef( Authorization, tailEdit );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-table-chain-link-tail-", (Integer)tailClassCode, "Classcode not recognized: " + Integer.toString(tailClassCode));
			}
		}
		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IBusModelSchemaRef.CLASS_CODE) {
				BusModelBuffSchemaRef retbuff = ((BusModelBuffSchemaRef)(schema.getBusModelBuffFactory().getFactorySchemaRef().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IBusModelSchemaRef readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamSchemaRef.readDerived";
		IBusModelSchemaRef buff;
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
	public IBusModelSchemaRef lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamSchemaRef.lockDerived";
		IBusModelSchemaRef buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelSchemaRef[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "BusModelRamSchemaRef.readAllDerived";
		IBusModelSchemaRef[] retList = new IBusModelSchemaRef[ dictByPKey.values().size() ];
		Iterator< BusModelBuffSchemaRef > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IBusModelSchemaRef[] readDerivedByTenantIdx( ISecureAuthorization Authorization,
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
			ArrayList<IBusModelSchemaRef> filteredList = new ArrayList<IBusModelSchemaRef>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelSchemaRef ) ) {
					filteredList.add( (IBusModelSchemaRef)buff );
				}
			}
			return( filteredList.toArray( new IBusModelSchemaRef[0] ) );
		}
	}

	@Override
	public IBusModelSchemaRef[] readDerivedBySchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 SchemaId )
	{
		final String S_ProcName = "BusModelRamSchemaRef.readDerivedBySchemaIdx";
		BusModelBuffSchemaRefBySchemaIdxKey key = (BusModelBuffSchemaRefBySchemaIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newBySchemaIdxKey();

		key.setRequiredSchemaId( SchemaId );
		IBusModelSchemaRef[] recArray;
		if( dictBySchemaIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef > subdictSchemaIdx
				= dictBySchemaIdx.get( key );
			recArray = new IBusModelSchemaRef[ subdictSchemaIdx.size() ];
			Iterator< BusModelBuffSchemaRef > iter = subdictSchemaIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef > subdictSchemaIdx
				= new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef >();
			dictBySchemaIdx.put( key, subdictSchemaIdx );
			recArray = new IBusModelSchemaRef[0];
		}
		return( recArray );
	}

	@Override
	public IBusModelSchemaRef readDerivedByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 SchemaId,
		String Name )
	{
		final String S_ProcName = "BusModelRamSchemaRef.readDerivedByUNameIdx";
		BusModelBuffSchemaRefByUNameIdxKey key = (BusModelBuffSchemaRefByUNameIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newByUNameIdxKey();

		key.setRequiredSchemaId( SchemaId );
		key.setRequiredName( Name );
		IBusModelSchemaRef buff;
		if( dictByUNameIdx.containsKey( key ) ) {
			buff = dictByUNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelSchemaRef[] readDerivedByRefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 RefSchemaId )
	{
		final String S_ProcName = "BusModelRamSchemaRef.readDerivedByRefSchemaIdx";
		BusModelBuffSchemaRefByRefSchemaIdxKey key = (BusModelBuffSchemaRefByRefSchemaIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newByRefSchemaIdxKey();

		key.setOptionalRefSchemaId( RefSchemaId );
		IBusModelSchemaRef[] recArray;
		if( dictByRefSchemaIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef > subdictRefSchemaIdx
				= dictByRefSchemaIdx.get( key );
			recArray = new IBusModelSchemaRef[ subdictRefSchemaIdx.size() ];
			Iterator< BusModelBuffSchemaRef > iter = subdictRefSchemaIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef > subdictRefSchemaIdx
				= new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef >();
			dictByRefSchemaIdx.put( key, subdictRefSchemaIdx );
			recArray = new IBusModelSchemaRef[0];
		}
		return( recArray );
	}

	@Override
	public IBusModelSchemaRef[] readDerivedByPrevIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 PrevId )
	{
		final String S_ProcName = "BusModelRamSchemaRef.readDerivedByPrevIdx";
		BusModelBuffSchemaRefByPrevIdxKey key = (BusModelBuffSchemaRefByPrevIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newByPrevIdxKey();

		key.setOptionalPrevId( PrevId );
		IBusModelSchemaRef[] recArray;
		if( dictByPrevIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef > subdictPrevIdx
				= dictByPrevIdx.get( key );
			recArray = new IBusModelSchemaRef[ subdictPrevIdx.size() ];
			Iterator< BusModelBuffSchemaRef > iter = subdictPrevIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef > subdictPrevIdx
				= new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef >();
			dictByPrevIdx.put( key, subdictPrevIdx );
			recArray = new IBusModelSchemaRef[0];
		}
		return( recArray );
	}

	@Override
	public IBusModelSchemaRef[] readDerivedByNextIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 NextId )
	{
		final String S_ProcName = "BusModelRamSchemaRef.readDerivedByNextIdx";
		BusModelBuffSchemaRefByNextIdxKey key = (BusModelBuffSchemaRefByNextIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newByNextIdxKey();

		key.setOptionalNextId( NextId );
		IBusModelSchemaRef[] recArray;
		if( dictByNextIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef > subdictNextIdx
				= dictByNextIdx.get( key );
			recArray = new IBusModelSchemaRef[ subdictNextIdx.size() ];
			Iterator< BusModelBuffSchemaRef > iter = subdictNextIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef > subdictNextIdx
				= new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef >();
			dictByNextIdx.put( key, subdictNextIdx );
			recArray = new IBusModelSchemaRef[0];
		}
		return( recArray );
	}

	@Override
	public IBusModelSchemaRef readDerivedByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "BusModelRamScope.readDerivedByIdIdx() ";
		IBusModelSchemaRef buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelSchemaRef readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamSchemaRef.readRec";
		IBusModelSchemaRef buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IBusModelSchemaRef.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelSchemaRef lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IBusModelSchemaRef buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IBusModelSchemaRef.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelSchemaRef[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "BusModelRamSchemaRef.readAllRec";
		IBusModelSchemaRef buff;
		ArrayList<IBusModelSchemaRef> filteredList = new ArrayList<IBusModelSchemaRef>();
		IBusModelSchemaRef[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelSchemaRef.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IBusModelSchemaRef[0] ) );
	}

	@Override
	public IBusModelSchemaRef readRecByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "BusModelRamScope.readRecByIdIdx() ";
		IBusModelSchemaRef buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == IBusModelScope.CLASS_CODE ) ) {
			return( (IBusModelSchemaRef)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IBusModelSchemaRef[] readRecByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TenantId )
	{
		final String S_ProcName = "BusModelRamScope.readRecByTenantIdx() ";
		IBusModelSchemaRef buff;
		ArrayList<IBusModelSchemaRef> filteredList = new ArrayList<IBusModelSchemaRef>();
		IBusModelSchemaRef[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelScope.CLASS_CODE ) ) {
				filteredList.add( (IBusModelSchemaRef)buff );
			}
		}
		return( filteredList.toArray( new IBusModelSchemaRef[0] ) );
	}

	@Override
	public IBusModelSchemaRef[] readRecBySchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 SchemaId )
	{
		final String S_ProcName = "BusModelRamSchemaRef.readRecBySchemaIdx() ";
		IBusModelSchemaRef buff;
		ArrayList<IBusModelSchemaRef> filteredList = new ArrayList<IBusModelSchemaRef>();
		IBusModelSchemaRef[] buffList = readDerivedBySchemaIdx( Authorization,
			SchemaId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelSchemaRef.CLASS_CODE ) ) {
				filteredList.add( (IBusModelSchemaRef)buff );
			}
		}
		return( filteredList.toArray( new IBusModelSchemaRef[0] ) );
	}

	@Override
	public IBusModelSchemaRef readRecByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 SchemaId,
		String Name )
	{
		final String S_ProcName = "BusModelRamSchemaRef.readRecByUNameIdx() ";
		IBusModelSchemaRef buff = readDerivedByUNameIdx( Authorization,
			SchemaId,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IBusModelSchemaRef.CLASS_CODE ) ) {
			return( (IBusModelSchemaRef)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IBusModelSchemaRef[] readRecByRefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 RefSchemaId )
	{
		final String S_ProcName = "BusModelRamSchemaRef.readRecByRefSchemaIdx() ";
		IBusModelSchemaRef buff;
		ArrayList<IBusModelSchemaRef> filteredList = new ArrayList<IBusModelSchemaRef>();
		IBusModelSchemaRef[] buffList = readDerivedByRefSchemaIdx( Authorization,
			RefSchemaId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelSchemaRef.CLASS_CODE ) ) {
				filteredList.add( (IBusModelSchemaRef)buff );
			}
		}
		return( filteredList.toArray( new IBusModelSchemaRef[0] ) );
	}

	@Override
	public IBusModelSchemaRef[] readRecByPrevIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 PrevId )
	{
		final String S_ProcName = "BusModelRamSchemaRef.readRecByPrevIdx() ";
		IBusModelSchemaRef buff;
		ArrayList<IBusModelSchemaRef> filteredList = new ArrayList<IBusModelSchemaRef>();
		IBusModelSchemaRef[] buffList = readDerivedByPrevIdx( Authorization,
			PrevId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelSchemaRef.CLASS_CODE ) ) {
				filteredList.add( (IBusModelSchemaRef)buff );
			}
		}
		return( filteredList.toArray( new IBusModelSchemaRef[0] ) );
	}

	@Override
	public IBusModelSchemaRef[] readRecByNextIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 NextId )
	{
		final String S_ProcName = "BusModelRamSchemaRef.readRecByNextIdx() ";
		IBusModelSchemaRef buff;
		ArrayList<IBusModelSchemaRef> filteredList = new ArrayList<IBusModelSchemaRef>();
		IBusModelSchemaRef[] buffList = readDerivedByNextIdx( Authorization,
			NextId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelSchemaRef.CLASS_CODE ) ) {
				filteredList.add( (IBusModelSchemaRef)buff );
			}
		}
		return( filteredList.toArray( new IBusModelSchemaRef[0] ) );
	}

	/**
	 *	Move the specified buffer up in the chain (i.e. to the previous position.)
	 *
	 *	@return	The refreshed buffer after it has been moved
	 */
	@Override
	public IBusModelSchemaRef moveRecUp( ISecureAuthorization Authorization,
		ICFKeyHash384 Id,
		int revision )
	{
		final String S_ProcName = "moveRecUp";

		IBusModelSchemaRef grandprev = null;
		IBusModelSchemaRef prev = null;
		IBusModelSchemaRef cur = null;
		IBusModelSchemaRef next = null;

		cur = schema.getTableSchemaRef().readDerivedByIdIdx(Authorization, Id);
		if( cur == null ) {
			throw new CFCollisionDetectedException( getClass(), S_ProcName, "Could not locate object" );
		}

		if( ( cur.getOptionalPrevId() == null ) )
		{
			return( (BusModelBuffSchemaRef)cur );
		}

		prev = (BusModelBuffSchemaRef)(schema.getTableSchemaRef().readDerivedByIdIdx(Authorization, cur.getOptionalPrevId() ));
		if( prev == null ) {
			throw new CFCollisionDetectedException( getClass(), S_ProcName, "Could not locate object.prev" );
		}

		if( ( prev.getOptionalPrevId() != null ) )
		{
			grandprev = (BusModelBuffSchemaRef)(schema.getTableSchemaRef().readDerivedByIdIdx(Authorization, prev.getOptionalPrevId() ));
			if( grandprev == null ) {
				throw new CFCollisionDetectedException( getClass(), S_ProcName, "Could not locate object.prev.prev" );
			}
		}

		if( ( cur.getOptionalNextId() != null ) )
		{
			next = (BusModelBuffSchemaRef)(schema.getTableSchemaRef().readDerivedByIdIdx(Authorization, cur.getOptionalNextId() ));
			if( next == null ) {
				throw new CFCollisionDetectedException( getClass(), S_ProcName, "Could not locate object.next" );
			}
		}

		int classCode = prev.getClassCode();
		IBusModelSchemaRef newInstance;
			if( classCode == IBusModelSchemaRef.CLASS_CODE ) {
				newInstance = schema.getBusModelBuffFactory().getFactorySchemaRef().newRec();
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-instantiate-buff-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		BusModelBuffSchemaRef editPrev = (BusModelBuffSchemaRef)newInstance;
		editPrev.set( prev );

		classCode = cur.getClassCode();
			if( classCode == IBusModelSchemaRef.CLASS_CODE ) {
				newInstance = schema.getBusModelBuffFactory().getFactorySchemaRef().newRec();
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-instantiate-buff-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		BusModelBuffSchemaRef editCur = (BusModelBuffSchemaRef)newInstance;
		editCur.set( cur );

		BusModelBuffSchemaRef editGrandprev = null;
		if( grandprev != null ) {
			classCode = grandprev.getClassCode();
			if( classCode == IBusModelSchemaRef.CLASS_CODE ) {
				newInstance = schema.getBusModelBuffFactory().getFactorySchemaRef().newRec();
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-instantiate-buff-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
			editGrandprev = (BusModelBuffSchemaRef)newInstance;
			editGrandprev.set( grandprev );
		}

		BusModelBuffSchemaRef editNext = null;
		if( next != null ) {
			classCode = next.getClassCode();
			if( classCode == IBusModelSchemaRef.CLASS_CODE ) {
				newInstance = schema.getBusModelBuffFactory().getFactorySchemaRef().newRec();
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-instantiate-buff-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
			editNext = (BusModelBuffSchemaRef)newInstance;
			editNext.set( next );
		}

		if( editGrandprev != null ) {
			editGrandprev.setOptionalLookupNext(cur.getRequiredId());
			editCur.setOptionalLookupPrev(grandprev.getRequiredId());
		}
		else {
			editCur.setOptionalLookupPrev((ICFKeyHash384)null);
		}

			editPrev.setOptionalLookupPrev(cur.getRequiredId());

			editCur.setOptionalLookupNext(prev.getRequiredId());

		if( next != null ) {
			editPrev.setOptionalLookupNext(next.getRequiredId());
			editNext.setOptionalLookupPrev(prev.getRequiredId());
		}
		else {
			editPrev.setOptionalLookupNext((ICFKeyHash384)null);
		}

		if( editGrandprev != null ) {
			classCode = editGrandprev.getClassCode();
			if( classCode == IBusModelSchemaRef.CLASS_CODE ) {
				schema.getTableSchemaRef().updateSchemaRef( Authorization, editGrandprev );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-update-grand-prev-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}

		classCode = editPrev.getClassCode();
			if( classCode == IBusModelSchemaRef.CLASS_CODE ) {
				schema.getTableSchemaRef().updateSchemaRef( Authorization, editPrev );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-update-prev-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}

		classCode = editCur.getClassCode();
			if( classCode == IBusModelSchemaRef.CLASS_CODE ) {
				schema.getTableSchemaRef().updateSchemaRef( Authorization, editCur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-update-cur-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}

		if( editNext != null ) {
			classCode = editNext.getClassCode();
			if( classCode == IBusModelSchemaRef.CLASS_CODE ) {
				schema.getTableSchemaRef().updateSchemaRef( Authorization, editNext );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-update-next-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}

		return( (BusModelBuffSchemaRef)editCur );
	}

	/**
	 *	Move the specified buffer down in the chain (i.e. to the next position.)
	 *
	 *	@return	The refreshed buffer after it has been moved
	 */
	@Override
	public IBusModelSchemaRef moveRecDown( ISecureAuthorization Authorization,
		ICFKeyHash384 Id,
		int revision )
	{
		final String S_ProcName = "moveRecDown";

		BusModelBuffSchemaRef prev = null;
		BusModelBuffSchemaRef cur = null;
		BusModelBuffSchemaRef next = null;
		BusModelBuffSchemaRef grandnext = null;

		cur = (BusModelBuffSchemaRef)(schema.getTableSchemaRef().readDerivedByIdIdx(Authorization, Id));
		if( cur == null ) {
			throw new CFCollisionDetectedException( getClass(), S_ProcName, "Could not locate object" );
		}

		if( ( cur.getOptionalNextId() == null ) )
		{
			return( (BusModelBuffSchemaRef)cur );
		}

		next = (BusModelBuffSchemaRef)(schema.getTableSchemaRef().readDerivedByIdIdx(Authorization, cur.getOptionalNextId() ));
		if( next == null ) {
			throw new CFCollisionDetectedException( getClass(), S_ProcName, "Could not locate object.next" );
		}

		if( ( next.getOptionalNextId() != null ) )
		{
			grandnext = (BusModelBuffSchemaRef)(schema.getTableSchemaRef().readDerivedByIdIdx(Authorization, next.getOptionalNextId() ));
			if( grandnext == null ) {
				throw new CFCollisionDetectedException( getClass(), S_ProcName, "Could not locate object.next.next" );
			}
		}

		if( ( cur.getOptionalPrevId() != null ) )
		{
			prev = (BusModelBuffSchemaRef)(schema.getTableSchemaRef().readDerivedByIdIdx(Authorization, cur.getOptionalPrevId() ));
			if( prev == null ) {
				throw new CFCollisionDetectedException( getClass(), S_ProcName, "Could not locate object.prev" );
			}
		}

		int classCode = cur.getClassCode();
		IBusModelSchemaRef newInstance;
			if( classCode == IBusModelSchemaRef.CLASS_CODE ) {
				newInstance = schema.getBusModelBuffFactory().getFactorySchemaRef().newRec();
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-instantiate-buff-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		BusModelBuffSchemaRef editCur = (BusModelBuffSchemaRef)newInstance;
		editCur.set( cur );

		classCode = next.getClassCode();
			if( classCode == IBusModelSchemaRef.CLASS_CODE ) {
				newInstance = schema.getBusModelBuffFactory().getFactorySchemaRef().newRec();
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-instantiate-buff-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		BusModelBuffSchemaRef editNext = (BusModelBuffSchemaRef)newInstance;
		editNext.set( next );

		BusModelBuffSchemaRef editGrandnext = null;
		if( grandnext != null ) {
			classCode = grandnext.getClassCode();
			if( classCode == IBusModelSchemaRef.CLASS_CODE ) {
				newInstance = schema.getBusModelBuffFactory().getFactorySchemaRef().newRec();
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-instantiate-buff-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
			editGrandnext = (BusModelBuffSchemaRef)newInstance;
			editGrandnext.set( grandnext );
		}

		BusModelBuffSchemaRef editPrev = null;
		if( prev != null ) {
			classCode = prev.getClassCode();
			if( classCode == IBusModelSchemaRef.CLASS_CODE ) {
				newInstance = schema.getBusModelBuffFactory().getFactorySchemaRef().newRec();
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-instantiate-buff-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
			editPrev = (BusModelBuffSchemaRef)newInstance;
			editPrev.set( prev );
		}

		if( prev != null ) {
			editPrev.setOptionalLookupNext(next.getRequiredId());
			editNext.setOptionalLookupPrev(prev.getRequiredId());
		}
		else {
			editNext.setOptionalLookupPrev((ICFKeyHash384)null);
		}

			editCur.setOptionalLookupPrev(next.getRequiredId());

			editNext.setOptionalLookupNext(cur.getRequiredId());

		if( editGrandnext != null ) {
			editCur.setOptionalLookupNext(grandnext.getRequiredId());
			editGrandnext.setOptionalLookupPrev(cur.getRequiredId());
		}
		else {
			editCur.setOptionalLookupNext((ICFKeyHash384)null);
		}

		if( editPrev != null ) {
			classCode = editPrev.getClassCode();
			if( classCode == IBusModelSchemaRef.CLASS_CODE ) {
				schema.getTableSchemaRef().updateSchemaRef( Authorization, editPrev );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-update-prev-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}

		classCode = editCur.getClassCode();
			if( classCode == IBusModelSchemaRef.CLASS_CODE ) {
				schema.getTableSchemaRef().updateSchemaRef( Authorization, editCur );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-update-cur-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}

		classCode = editNext.getClassCode();
			if( classCode == IBusModelSchemaRef.CLASS_CODE ) {
				schema.getTableSchemaRef().updateSchemaRef( Authorization, editNext );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-update-next-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}

		if( editGrandnext != null ) {
			classCode = editGrandnext.getClassCode();
			if( classCode == IBusModelSchemaRef.CLASS_CODE ) {
				schema.getTableSchemaRef().updateSchemaRef( Authorization, editGrandnext );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-update-grand-next-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}

		return( (BusModelBuffSchemaRef)editCur );
	}

	public IBusModelSchemaRef updateSchemaRef( ISecureAuthorization Authorization,
		IBusModelSchemaRef iBuff )
	{
		BusModelBuffSchemaRef Buff = (BusModelBuffSchemaRef)(schema.getTableScope().updateScope( Authorization,	iBuff ));
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		BusModelBuffSchemaRef existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateSchemaRef",
				"Existing record not found",
				"Existing record not found",
				"SchemaRef",
				"SchemaRef",
				pkey );
		}
		BusModelBuffSchemaRefBySchemaIdxKey existingKeySchemaIdx = (BusModelBuffSchemaRefBySchemaIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newBySchemaIdxKey();
		existingKeySchemaIdx.setRequiredSchemaId( existing.getRequiredSchemaId() );

		BusModelBuffSchemaRefBySchemaIdxKey newKeySchemaIdx = (BusModelBuffSchemaRefBySchemaIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newBySchemaIdxKey();
		newKeySchemaIdx.setRequiredSchemaId( Buff.getRequiredSchemaId() );

		BusModelBuffSchemaRefByUNameIdxKey existingKeyUNameIdx = (BusModelBuffSchemaRefByUNameIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newByUNameIdxKey();
		existingKeyUNameIdx.setRequiredSchemaId( existing.getRequiredSchemaId() );
		existingKeyUNameIdx.setRequiredName( existing.getRequiredName() );

		BusModelBuffSchemaRefByUNameIdxKey newKeyUNameIdx = (BusModelBuffSchemaRefByUNameIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newByUNameIdxKey();
		newKeyUNameIdx.setRequiredSchemaId( Buff.getRequiredSchemaId() );
		newKeyUNameIdx.setRequiredName( Buff.getRequiredName() );

		BusModelBuffSchemaRefByRefSchemaIdxKey existingKeyRefSchemaIdx = (BusModelBuffSchemaRefByRefSchemaIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newByRefSchemaIdxKey();
		existingKeyRefSchemaIdx.setOptionalRefSchemaId( existing.getOptionalRefSchemaId() );

		BusModelBuffSchemaRefByRefSchemaIdxKey newKeyRefSchemaIdx = (BusModelBuffSchemaRefByRefSchemaIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newByRefSchemaIdxKey();
		newKeyRefSchemaIdx.setOptionalRefSchemaId( Buff.getOptionalRefSchemaId() );

		BusModelBuffSchemaRefByPrevIdxKey existingKeyPrevIdx = (BusModelBuffSchemaRefByPrevIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newByPrevIdxKey();
		existingKeyPrevIdx.setOptionalPrevId( existing.getOptionalPrevId() );

		BusModelBuffSchemaRefByPrevIdxKey newKeyPrevIdx = (BusModelBuffSchemaRefByPrevIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newByPrevIdxKey();
		newKeyPrevIdx.setOptionalPrevId( Buff.getOptionalPrevId() );

		BusModelBuffSchemaRefByNextIdxKey existingKeyNextIdx = (BusModelBuffSchemaRefByNextIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newByNextIdxKey();
		existingKeyNextIdx.setOptionalNextId( existing.getOptionalNextId() );

		BusModelBuffSchemaRefByNextIdxKey newKeyNextIdx = (BusModelBuffSchemaRefByNextIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newByNextIdxKey();
		newKeyNextIdx.setOptionalNextId( Buff.getOptionalNextId() );

		// Check unique indexes

		if( ! existingKeyUNameIdx.equals( newKeyUNameIdx ) ) {
			if( dictByUNameIdx.containsKey( newKeyUNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateSchemaRef",
					"SchemaRefUNameIdx",
					"SchemaRefUNameIdx",
					newKeyUNameIdx );
			}
		}

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableScope().readDerivedByIdIdx( Authorization,
						Buff.getRequiredId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateSchemaRef",
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"Scope",
						"Scope",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableSchemaDef().readDerivedByIdIdx( Authorization,
						Buff.getRequiredSchemaId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateSchemaRef",
						"Container",
						"Container",
						"Schema",
						"Schema",
						"SchemaDef",
						"SchemaDef",
						null );
				}
			}
		}

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictBySchemaIdx.get( existingKeySchemaIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictBySchemaIdx.containsKey( newKeySchemaIdx ) ) {
			subdict = dictBySchemaIdx.get( newKeySchemaIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef >();
			dictBySchemaIdx.put( newKeySchemaIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByUNameIdx.remove( existingKeyUNameIdx );
		dictByUNameIdx.put( newKeyUNameIdx, Buff );

		subdict = dictByRefSchemaIdx.get( existingKeyRefSchemaIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByRefSchemaIdx.containsKey( newKeyRefSchemaIdx ) ) {
			subdict = dictByRefSchemaIdx.get( newKeyRefSchemaIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef >();
			dictByRefSchemaIdx.put( newKeyRefSchemaIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByPrevIdx.get( existingKeyPrevIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByPrevIdx.containsKey( newKeyPrevIdx ) ) {
			subdict = dictByPrevIdx.get( newKeyPrevIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef >();
			dictByPrevIdx.put( newKeyPrevIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByNextIdx.get( existingKeyNextIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByNextIdx.containsKey( newKeyNextIdx ) ) {
			subdict = dictByNextIdx.get( newKeyNextIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef >();
			dictByNextIdx.put( newKeyNextIdx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteSchemaRef( ISecureAuthorization Authorization,
		IBusModelSchemaRef iBuff )
	{
		final String S_ProcName = "BusModelRamSchemaRefTable.deleteSchemaRef() ";
		BusModelBuffSchemaRef Buff = (BusModelBuffSchemaRef)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		BusModelBuffSchemaRef existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteSchemaRef",
				pkey );
		}
		ICFKeyHash384 varSchemaId = existing.getRequiredSchemaId();
		BusModelBuffSchemaDef container = (BusModelBuffSchemaDef)(schema.getTableSchemaDef().readDerivedByIdIdx( Authorization,
			varSchemaId ));
		if( container == null ) {
			throw new CFNullArgumentException( getClass(),
				S_ProcName,
				0,
				"container" );
		}

		ICFKeyHash384 prevId = existing.getOptionalPrevId();
		ICFKeyHash384 nextId = existing.getOptionalNextId();

		BusModelBuffSchemaRef prev = null;
		if( ( prevId != null ) )
		{
			prev = (BusModelBuffSchemaRef)(schema.getTableSchemaRef().readDerivedByIdIdx( Authorization,
				prevId ));
			if( prev == null ) {
				throw new CFNullArgumentException( getClass(),
					S_ProcName,
					0,
					"prev" );
			}
			BusModelBuffSchemaRef editPrev;
			classCode = prev.getClassCode();
			if( classCode == IBusModelSchemaRef.CLASS_CODE ) {
				editPrev = (BusModelBuffSchemaRef)(schema.getBusModelBuffFactory().getFactorySchemaRef().newRec());
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-update-prev-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
			editPrev.set( prev );
			editPrev.setOptionalLookupNext(nextId);
			if( classCode == IBusModelSchemaRef.CLASS_CODE ) {
				schema.getTableSchemaRef().updateSchemaRef( Authorization, editPrev );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-edit-prev-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}

		BusModelBuffSchemaRef next = null;
		if( ( nextId != null ) )
		{
			next = (BusModelBuffSchemaRef)(schema.getTableSchemaRef().readDerivedByIdIdx( Authorization,
				nextId ));
			if( next == null ) {
				throw new CFNullArgumentException( getClass(),
					S_ProcName,
					0,
					"next" );
			}
			BusModelBuffSchemaRef editNext;
			classCode = next.getClassCode();
			if( classCode == IBusModelSchemaRef.CLASS_CODE ) {
				editNext = (BusModelBuffSchemaRef)(schema.getBusModelBuffFactory().getFactorySchemaRef().newRec());
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-update-next-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
			editNext.set( next );
			editNext.setOptionalLookupPrev(prevId);
			if( classCode == IBusModelSchemaRef.CLASS_CODE ) {
				schema.getTableSchemaRef().updateSchemaRef( Authorization, editNext );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-delete-edit-next-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}

		BusModelBuffSchemaRefBySchemaIdxKey keySchemaIdx = (BusModelBuffSchemaRefBySchemaIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newBySchemaIdxKey();
		keySchemaIdx.setRequiredSchemaId( existing.getRequiredSchemaId() );

		BusModelBuffSchemaRefByUNameIdxKey keyUNameIdx = (BusModelBuffSchemaRefByUNameIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newByUNameIdxKey();
		keyUNameIdx.setRequiredSchemaId( existing.getRequiredSchemaId() );
		keyUNameIdx.setRequiredName( existing.getRequiredName() );

		BusModelBuffSchemaRefByRefSchemaIdxKey keyRefSchemaIdx = (BusModelBuffSchemaRefByRefSchemaIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newByRefSchemaIdxKey();
		keyRefSchemaIdx.setOptionalRefSchemaId( existing.getOptionalRefSchemaId() );

		BusModelBuffSchemaRefByPrevIdxKey keyPrevIdx = (BusModelBuffSchemaRefByPrevIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newByPrevIdxKey();
		keyPrevIdx.setOptionalPrevId( existing.getOptionalPrevId() );

		BusModelBuffSchemaRefByNextIdxKey keyNextIdx = (BusModelBuffSchemaRefByNextIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newByNextIdxKey();
		keyNextIdx.setOptionalNextId( existing.getOptionalNextId() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, BusModelBuffSchemaRef > subdict;

		dictByPKey.remove( pkey );

		subdict = dictBySchemaIdx.get( keySchemaIdx );
		subdict.remove( pkey );

		dictByUNameIdx.remove( keyUNameIdx );

		subdict = dictByRefSchemaIdx.get( keyRefSchemaIdx );
		subdict.remove( pkey );

		subdict = dictByPrevIdx.get( keyPrevIdx );
		subdict.remove( pkey );

		subdict = dictByNextIdx.get( keyNextIdx );
		subdict.remove( pkey );

		schema.getTableScope().deleteScope( Authorization,
			Buff );
	}
	@Override
	public void deleteSchemaRefBySchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argSchemaId )
	{
		BusModelBuffSchemaRefBySchemaIdxKey key = (BusModelBuffSchemaRefBySchemaIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newBySchemaIdxKey();
		key.setRequiredSchemaId( argSchemaId );
		deleteSchemaRefBySchemaIdx( Authorization, key );
	}

	@Override
	public void deleteSchemaRefBySchemaIdx( ISecureAuthorization Authorization,
		IBusModelSchemaRefBySchemaIdxKey argKey )
	{
		BusModelBuffSchemaRef cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffSchemaRef> matchSet = new LinkedList<BusModelBuffSchemaRef>();
		Iterator<BusModelBuffSchemaRef> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffSchemaRef> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffSchemaRef)(schema.getTableSchemaRef().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteSchemaRef( Authorization, cur );
		}
	}

	@Override
	public void deleteSchemaRefByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argSchemaId,
		String argName )
	{
		BusModelBuffSchemaRefByUNameIdxKey key = (BusModelBuffSchemaRefByUNameIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newByUNameIdxKey();
		key.setRequiredSchemaId( argSchemaId );
		key.setRequiredName( argName );
		deleteSchemaRefByUNameIdx( Authorization, key );
	}

	@Override
	public void deleteSchemaRefByUNameIdx( ISecureAuthorization Authorization,
		IBusModelSchemaRefByUNameIdxKey argKey )
	{
		BusModelBuffSchemaRef cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffSchemaRef> matchSet = new LinkedList<BusModelBuffSchemaRef>();
		Iterator<BusModelBuffSchemaRef> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffSchemaRef> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffSchemaRef)(schema.getTableSchemaRef().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteSchemaRef( Authorization, cur );
		}
	}

	@Override
	public void deleteSchemaRefByRefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argRefSchemaId )
	{
		BusModelBuffSchemaRefByRefSchemaIdxKey key = (BusModelBuffSchemaRefByRefSchemaIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newByRefSchemaIdxKey();
		key.setOptionalRefSchemaId( argRefSchemaId );
		deleteSchemaRefByRefSchemaIdx( Authorization, key );
	}

	@Override
	public void deleteSchemaRefByRefSchemaIdx( ISecureAuthorization Authorization,
		IBusModelSchemaRefByRefSchemaIdxKey argKey )
	{
		BusModelBuffSchemaRef cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalRefSchemaId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffSchemaRef> matchSet = new LinkedList<BusModelBuffSchemaRef>();
		Iterator<BusModelBuffSchemaRef> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffSchemaRef> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffSchemaRef)(schema.getTableSchemaRef().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteSchemaRef( Authorization, cur );
		}
	}

	@Override
	public void deleteSchemaRefByPrevIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argPrevId )
	{
		BusModelBuffSchemaRefByPrevIdxKey key = (BusModelBuffSchemaRefByPrevIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newByPrevIdxKey();
		key.setOptionalPrevId( argPrevId );
		deleteSchemaRefByPrevIdx( Authorization, key );
	}

	@Override
	public void deleteSchemaRefByPrevIdx( ISecureAuthorization Authorization,
		IBusModelSchemaRefByPrevIdxKey argKey )
	{
		BusModelBuffSchemaRef cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalPrevId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffSchemaRef> matchSet = new LinkedList<BusModelBuffSchemaRef>();
		Iterator<BusModelBuffSchemaRef> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffSchemaRef> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffSchemaRef)(schema.getTableSchemaRef().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteSchemaRef( Authorization, cur );
		}
	}

	@Override
	public void deleteSchemaRefByNextIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argNextId )
	{
		BusModelBuffSchemaRefByNextIdxKey key = (BusModelBuffSchemaRefByNextIdxKey)schema.getBusModelBuffFactory().getFactorySchemaRef().newByNextIdxKey();
		key.setOptionalNextId( argNextId );
		deleteSchemaRefByNextIdx( Authorization, key );
	}

	@Override
	public void deleteSchemaRefByNextIdx( ISecureAuthorization Authorization,
		IBusModelSchemaRefByNextIdxKey argKey )
	{
		BusModelBuffSchemaRef cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalNextId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffSchemaRef> matchSet = new LinkedList<BusModelBuffSchemaRef>();
		Iterator<BusModelBuffSchemaRef> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffSchemaRef> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffSchemaRef)(schema.getTableSchemaRef().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteSchemaRef( Authorization, cur );
		}
	}

	@Override
	public void deleteSchemaRefByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		BusModelBuffSchemaRef cur;
		LinkedList<BusModelBuffSchemaRef> matchSet = new LinkedList<BusModelBuffSchemaRef>();
		Iterator<BusModelBuffSchemaRef> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffSchemaRef> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffSchemaRef)(schema.getTableSchemaRef().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteSchemaRef( Authorization, cur );
		}
	}

	@Override
	public void deleteSchemaRefByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argTenantId )
	{
		BusModelBuffScopeByTenantIdxKey key = (BusModelBuffScopeByTenantIdxKey)schema.getBusModelBuffFactory().getFactoryScope().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteSchemaRefByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteSchemaRefByTenantIdx( ISecureAuthorization Authorization,
		IBusModelScopeByTenantIdxKey argKey )
	{
		BusModelBuffSchemaRef cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffSchemaRef> matchSet = new LinkedList<BusModelBuffSchemaRef>();
		Iterator<BusModelBuffSchemaRef> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffSchemaRef> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffSchemaRef)(schema.getTableSchemaRef().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteSchemaRef( Authorization, cur );
		}
	}
}

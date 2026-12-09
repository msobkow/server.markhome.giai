
// Description: Java 25 in-memory RAM DbIO implementation for ServerObjFunc.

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
 *	BusModelRamServerObjFuncTable in-memory RAM DbIO implementation
 *	for ServerObjFunc.
 */
public class BusModelRamServerObjFuncTable
	implements IBusModelServerObjFuncTable
{
	private IBusModelSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				BusModelBuffServerObjFunc > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				BusModelBuffServerObjFunc >();
	private Map< BusModelBuffServerObjFuncByRetTblIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffServerObjFunc >> dictByRetTblIdx
		= new HashMap< BusModelBuffServerObjFuncByRetTblIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffServerObjFunc >>();

	public BusModelRamServerObjFuncTable( IBusModelSchema argSchema ) {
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
	public IBusModelServerObjFunc createServerObjFunc( ISecureAuthorization Authorization,
		IBusModelServerObjFunc iBuff )
	{
		final String S_ProcName = "createServerObjFunc";
		
		BusModelBuffServerObjFunc Buff = (BusModelBuffServerObjFunc)(schema.getTableServerMethod().createServerMethod( Authorization,
			iBuff ));
		$implCommaIJavaOptAtomType$ pkey;
		pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		BusModelBuffServerObjFuncByRetTblIdxKey keyRetTblIdx = (BusModelBuffServerObjFuncByRetTblIdxKey)schema.getBusModelBuffFactory().getFactoryServerObjFunc().newByRetTblIdxKey();
		keyRetTblIdx.setOptionalRetTableId( Buff.getOptionalRetTableId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableServerMethod().readDerivedByIdIdx( Authorization,
						Buff.getRequiredId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"ServerMethod",
						"ServerMethod",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, BusModelBuffServerObjFunc > subdictRetTblIdx;
		if( dictByRetTblIdx.containsKey( keyRetTblIdx ) ) {
			subdictRetTblIdx = dictByRetTblIdx.get( keyRetTblIdx );
		}
		else {
			subdictRetTblIdx = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffServerObjFunc >();
			dictByRetTblIdx.put( keyRetTblIdx, subdictRetTblIdx );
		}
		subdictRetTblIdx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IBusModelServerObjFunc.CLASS_CODE) {
				BusModelBuffServerObjFunc retbuff = ((BusModelBuffServerObjFunc)(schema.getBusModelBuffFactory().getFactoryServerObjFunc().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IBusModelServerObjFunc readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamServerObjFunc.readDerived";
		IBusModelServerObjFunc buff;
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
	public IBusModelServerObjFunc lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamServerObjFunc.lockDerived";
		IBusModelServerObjFunc buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelServerObjFunc[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "BusModelRamServerObjFunc.readAllDerived";
		IBusModelServerObjFunc[] retList = new IBusModelServerObjFunc[ dictByPKey.values().size() ];
		Iterator< BusModelBuffServerObjFunc > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IBusModelServerObjFunc[] readDerivedByTenantIdx( ISecureAuthorization Authorization,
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
			ArrayList<IBusModelServerObjFunc> filteredList = new ArrayList<IBusModelServerObjFunc>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelServerObjFunc ) ) {
					filteredList.add( (IBusModelServerObjFunc)buff );
				}
			}
			return( filteredList.toArray( new IBusModelServerObjFunc[0] ) );
		}
	}

	@Override
	public IBusModelServerObjFunc readDerivedByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TableId,
		String Name )
	{
		final String S_ProcName = "BusModelRamServerMethod.readDerivedByUNameIdx";
		IBusModelServerMethod buff = schema.getTableServerMethod().readDerivedByUNameIdx( Authorization,
			TableId,
			Name );
		if( buff == null ) {
			return( null );
		}
		else if( buff instanceof IBusModelServerObjFunc ) {
			return( (IBusModelServerObjFunc)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IBusModelServerObjFunc[] readDerivedByMethTableIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TableId )
	{
		final String S_ProcName = "BusModelRamServerMethod.readDerivedByMethTableIdx";
		IBusModelServerMethod buffList[] = schema.getTableServerMethod().readDerivedByMethTableIdx( Authorization,
			TableId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IBusModelServerMethod buff;
			ArrayList<IBusModelServerObjFunc> filteredList = new ArrayList<IBusModelServerObjFunc>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelServerObjFunc ) ) {
					filteredList.add( (IBusModelServerObjFunc)buff );
				}
			}
			return( filteredList.toArray( new IBusModelServerObjFunc[0] ) );
		}
	}

	@Override
	public IBusModelServerObjFunc[] readDerivedByMethCodeVisIdx( ISecureAuthorization Authorization,
		IBusModelPubSchema.CodeVisibilityEnum CodeVis )
	{
		final String S_ProcName = "BusModelRamServerMethod.readDerivedByMethCodeVisIdx";
		IBusModelServerMethod buffList[] = schema.getTableServerMethod().readDerivedByMethCodeVisIdx( Authorization,
			CodeVis );
		if( buffList == null ) {
			return( null );
		}
		else {
			IBusModelServerMethod buff;
			ArrayList<IBusModelServerObjFunc> filteredList = new ArrayList<IBusModelServerObjFunc>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelServerObjFunc ) ) {
					filteredList.add( (IBusModelServerObjFunc)buff );
				}
			}
			return( filteredList.toArray( new IBusModelServerObjFunc[0] ) );
		}
	}

	@Override
	public IBusModelServerObjFunc[] readDerivedByMethTableVisIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TableId,
		IBusModelPubSchema.CodeVisibilityEnum CodeVis )
	{
		final String S_ProcName = "BusModelRamServerMethod.readDerivedByMethTableVisIdx";
		IBusModelServerMethod buffList[] = schema.getTableServerMethod().readDerivedByMethTableVisIdx( Authorization,
			TableId,
			CodeVis );
		if( buffList == null ) {
			return( null );
		}
		else {
			IBusModelServerMethod buff;
			ArrayList<IBusModelServerObjFunc> filteredList = new ArrayList<IBusModelServerObjFunc>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelServerObjFunc ) ) {
					filteredList.add( (IBusModelServerObjFunc)buff );
				}
			}
			return( filteredList.toArray( new IBusModelServerObjFunc[0] ) );
		}
	}

	@Override
	public IBusModelServerObjFunc[] readDerivedByDefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 DefSchemaId )
	{
		final String S_ProcName = "BusModelRamServerMethod.readDerivedByDefSchemaIdx";
		IBusModelServerMethod buffList[] = schema.getTableServerMethod().readDerivedByDefSchemaIdx( Authorization,
			DefSchemaId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IBusModelServerMethod buff;
			ArrayList<IBusModelServerObjFunc> filteredList = new ArrayList<IBusModelServerObjFunc>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelServerObjFunc ) ) {
					filteredList.add( (IBusModelServerObjFunc)buff );
				}
			}
			return( filteredList.toArray( new IBusModelServerObjFunc[0] ) );
		}
	}

	@Override
	public IBusModelServerObjFunc[] readDerivedByRetTblIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 RetTableId )
	{
		final String S_ProcName = "BusModelRamServerObjFunc.readDerivedByRetTblIdx";
		BusModelBuffServerObjFuncByRetTblIdxKey key = (BusModelBuffServerObjFuncByRetTblIdxKey)schema.getBusModelBuffFactory().getFactoryServerObjFunc().newByRetTblIdxKey();

		key.setOptionalRetTableId( RetTableId );
		IBusModelServerObjFunc[] recArray;
		if( dictByRetTblIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffServerObjFunc > subdictRetTblIdx
				= dictByRetTblIdx.get( key );
			recArray = new IBusModelServerObjFunc[ subdictRetTblIdx.size() ];
			Iterator< BusModelBuffServerObjFunc > iter = subdictRetTblIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffServerObjFunc > subdictRetTblIdx
				= new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffServerObjFunc >();
			dictByRetTblIdx.put( key, subdictRetTblIdx );
			recArray = new IBusModelServerObjFunc[0];
		}
		return( recArray );
	}

	@Override
	public IBusModelServerObjFunc readDerivedByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "BusModelRamScope.readDerivedByIdIdx() ";
		IBusModelServerObjFunc buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelServerObjFunc readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamServerObjFunc.readRec";
		IBusModelServerObjFunc buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IBusModelServerObjFunc.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelServerObjFunc lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IBusModelServerObjFunc buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IBusModelServerObjFunc.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelServerObjFunc[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "BusModelRamServerObjFunc.readAllRec";
		IBusModelServerObjFunc buff;
		ArrayList<IBusModelServerObjFunc> filteredList = new ArrayList<IBusModelServerObjFunc>();
		IBusModelServerObjFunc[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelServerObjFunc.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IBusModelServerObjFunc[0] ) );
	}

	@Override
	public IBusModelServerObjFunc readRecByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "BusModelRamScope.readRecByIdIdx() ";
		IBusModelServerObjFunc buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == IBusModelScope.CLASS_CODE ) ) {
			return( (IBusModelServerObjFunc)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IBusModelServerObjFunc[] readRecByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TenantId )
	{
		final String S_ProcName = "BusModelRamScope.readRecByTenantIdx() ";
		IBusModelServerObjFunc buff;
		ArrayList<IBusModelServerObjFunc> filteredList = new ArrayList<IBusModelServerObjFunc>();
		IBusModelServerObjFunc[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelScope.CLASS_CODE ) ) {
				filteredList.add( (IBusModelServerObjFunc)buff );
			}
		}
		return( filteredList.toArray( new IBusModelServerObjFunc[0] ) );
	}

	@Override
	public IBusModelServerObjFunc readRecByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TableId,
		String Name )
	{
		final String S_ProcName = "BusModelRamServerMethod.readRecByUNameIdx() ";
		IBusModelServerObjFunc buff = readDerivedByUNameIdx( Authorization,
			TableId,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IBusModelServerMethod.CLASS_CODE ) ) {
			return( (IBusModelServerObjFunc)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IBusModelServerObjFunc[] readRecByMethTableIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TableId )
	{
		final String S_ProcName = "BusModelRamServerMethod.readRecByMethTableIdx() ";
		IBusModelServerObjFunc buff;
		ArrayList<IBusModelServerObjFunc> filteredList = new ArrayList<IBusModelServerObjFunc>();
		IBusModelServerObjFunc[] buffList = readDerivedByMethTableIdx( Authorization,
			TableId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelServerMethod.CLASS_CODE ) ) {
				filteredList.add( (IBusModelServerObjFunc)buff );
			}
		}
		return( filteredList.toArray( new IBusModelServerObjFunc[0] ) );
	}

	@Override
	public IBusModelServerObjFunc[] readRecByMethCodeVisIdx( ISecureAuthorization Authorization,
		IBusModelPubSchema.CodeVisibilityEnum CodeVis )
	{
		final String S_ProcName = "BusModelRamServerMethod.readRecByMethCodeVisIdx() ";
		IBusModelServerObjFunc buff;
		ArrayList<IBusModelServerObjFunc> filteredList = new ArrayList<IBusModelServerObjFunc>();
		IBusModelServerObjFunc[] buffList = readDerivedByMethCodeVisIdx( Authorization,
			CodeVis );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelServerMethod.CLASS_CODE ) ) {
				filteredList.add( (IBusModelServerObjFunc)buff );
			}
		}
		return( filteredList.toArray( new IBusModelServerObjFunc[0] ) );
	}

	@Override
	public IBusModelServerObjFunc[] readRecByMethTableVisIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TableId,
		IBusModelPubSchema.CodeVisibilityEnum CodeVis )
	{
		final String S_ProcName = "BusModelRamServerMethod.readRecByMethTableVisIdx() ";
		IBusModelServerObjFunc buff;
		ArrayList<IBusModelServerObjFunc> filteredList = new ArrayList<IBusModelServerObjFunc>();
		IBusModelServerObjFunc[] buffList = readDerivedByMethTableVisIdx( Authorization,
			TableId,
			CodeVis );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelServerMethod.CLASS_CODE ) ) {
				filteredList.add( (IBusModelServerObjFunc)buff );
			}
		}
		return( filteredList.toArray( new IBusModelServerObjFunc[0] ) );
	}

	@Override
	public IBusModelServerObjFunc[] readRecByDefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 DefSchemaId )
	{
		final String S_ProcName = "BusModelRamServerMethod.readRecByDefSchemaIdx() ";
		IBusModelServerObjFunc buff;
		ArrayList<IBusModelServerObjFunc> filteredList = new ArrayList<IBusModelServerObjFunc>();
		IBusModelServerObjFunc[] buffList = readDerivedByDefSchemaIdx( Authorization,
			DefSchemaId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelServerMethod.CLASS_CODE ) ) {
				filteredList.add( (IBusModelServerObjFunc)buff );
			}
		}
		return( filteredList.toArray( new IBusModelServerObjFunc[0] ) );
	}

	@Override
	public IBusModelServerObjFunc[] readRecByRetTblIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 RetTableId )
	{
		final String S_ProcName = "BusModelRamServerObjFunc.readRecByRetTblIdx() ";
		IBusModelServerObjFunc buff;
		ArrayList<IBusModelServerObjFunc> filteredList = new ArrayList<IBusModelServerObjFunc>();
		IBusModelServerObjFunc[] buffList = readDerivedByRetTblIdx( Authorization,
			RetTableId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelServerObjFunc.CLASS_CODE ) ) {
				filteredList.add( (IBusModelServerObjFunc)buff );
			}
		}
		return( filteredList.toArray( new IBusModelServerObjFunc[0] ) );
	}

	public IBusModelServerObjFunc updateServerObjFunc( ISecureAuthorization Authorization,
		IBusModelServerObjFunc iBuff )
	{
		BusModelBuffServerObjFunc Buff = (BusModelBuffServerObjFunc)(schema.getTableServerMethod().updateServerMethod( Authorization,	iBuff ));
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		BusModelBuffServerObjFunc existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateServerObjFunc",
				"Existing record not found",
				"Existing record not found",
				"ServerObjFunc",
				"ServerObjFunc",
				pkey );
		}
		BusModelBuffServerObjFuncByRetTblIdxKey existingKeyRetTblIdx = (BusModelBuffServerObjFuncByRetTblIdxKey)schema.getBusModelBuffFactory().getFactoryServerObjFunc().newByRetTblIdxKey();
		existingKeyRetTblIdx.setOptionalRetTableId( existing.getOptionalRetTableId() );

		BusModelBuffServerObjFuncByRetTblIdxKey newKeyRetTblIdx = (BusModelBuffServerObjFuncByRetTblIdxKey)schema.getBusModelBuffFactory().getFactoryServerObjFunc().newByRetTblIdxKey();
		newKeyRetTblIdx.setOptionalRetTableId( Buff.getOptionalRetTableId() );

		// Check unique indexes

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableServerMethod().readDerivedByIdIdx( Authorization,
						Buff.getRequiredId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateServerObjFunc",
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"ServerMethod",
						"ServerMethod",
						null );
				}
			}
		}

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, BusModelBuffServerObjFunc > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByRetTblIdx.get( existingKeyRetTblIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByRetTblIdx.containsKey( newKeyRetTblIdx ) ) {
			subdict = dictByRetTblIdx.get( newKeyRetTblIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffServerObjFunc >();
			dictByRetTblIdx.put( newKeyRetTblIdx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteServerObjFunc( ISecureAuthorization Authorization,
		IBusModelServerObjFunc iBuff )
	{
		final String S_ProcName = "BusModelRamServerObjFuncTable.deleteServerObjFunc() ";
		BusModelBuffServerObjFunc Buff = (BusModelBuffServerObjFunc)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		BusModelBuffServerObjFunc existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteServerObjFunc",
				pkey );
		}
		// Short circuit self-referential code to prevent stack overflows
		Object arrCheckParams[] = schema.getTableParam().readDerivedByServerMethodIdx( Authorization,
						existing.getRequiredId() );
		if( arrCheckParams.length > 0 ) {
			schema.getTableParam().deleteParamByServerMethodIdx( Authorization,
						existing.getRequiredId() );
		}
		BusModelBuffServerObjFuncByRetTblIdxKey keyRetTblIdx = (BusModelBuffServerObjFuncByRetTblIdxKey)schema.getBusModelBuffFactory().getFactoryServerObjFunc().newByRetTblIdxKey();
		keyRetTblIdx.setOptionalRetTableId( existing.getOptionalRetTableId() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, BusModelBuffServerObjFunc > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByRetTblIdx.get( keyRetTblIdx );
		subdict.remove( pkey );

		schema.getTableServerMethod().deleteServerMethod( Authorization,
			Buff );
	}
	@Override
	public void deleteServerObjFuncByRetTblIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argRetTableId )
	{
		BusModelBuffServerObjFuncByRetTblIdxKey key = (BusModelBuffServerObjFuncByRetTblIdxKey)schema.getBusModelBuffFactory().getFactoryServerObjFunc().newByRetTblIdxKey();
		key.setOptionalRetTableId( argRetTableId );
		deleteServerObjFuncByRetTblIdx( Authorization, key );
	}

	@Override
	public void deleteServerObjFuncByRetTblIdx( ISecureAuthorization Authorization,
		IBusModelServerObjFuncByRetTblIdxKey argKey )
	{
		BusModelBuffServerObjFunc cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalRetTableId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffServerObjFunc> matchSet = new LinkedList<BusModelBuffServerObjFunc>();
		Iterator<BusModelBuffServerObjFunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffServerObjFunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffServerObjFunc)(schema.getTableServerObjFunc().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteServerObjFunc( Authorization, cur );
		}
	}

	@Override
	public void deleteServerObjFuncByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argTableId,
		String argName )
	{
		BusModelBuffServerMethodByUNameIdxKey key = (BusModelBuffServerMethodByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryServerMethod().newByUNameIdxKey();
		key.setRequiredTableId( argTableId );
		key.setRequiredName( argName );
		deleteServerObjFuncByUNameIdx( Authorization, key );
	}

	@Override
	public void deleteServerObjFuncByUNameIdx( ISecureAuthorization Authorization,
		IBusModelServerMethodByUNameIdxKey argKey )
	{
		BusModelBuffServerObjFunc cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffServerObjFunc> matchSet = new LinkedList<BusModelBuffServerObjFunc>();
		Iterator<BusModelBuffServerObjFunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffServerObjFunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffServerObjFunc)(schema.getTableServerObjFunc().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteServerObjFunc( Authorization, cur );
		}
	}

	@Override
	public void deleteServerObjFuncByMethTableIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argTableId )
	{
		BusModelBuffServerMethodByMethTableIdxKey key = (BusModelBuffServerMethodByMethTableIdxKey)schema.getBusModelBuffFactory().getFactoryServerMethod().newByMethTableIdxKey();
		key.setRequiredTableId( argTableId );
		deleteServerObjFuncByMethTableIdx( Authorization, key );
	}

	@Override
	public void deleteServerObjFuncByMethTableIdx( ISecureAuthorization Authorization,
		IBusModelServerMethodByMethTableIdxKey argKey )
	{
		BusModelBuffServerObjFunc cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffServerObjFunc> matchSet = new LinkedList<BusModelBuffServerObjFunc>();
		Iterator<BusModelBuffServerObjFunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffServerObjFunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffServerObjFunc)(schema.getTableServerObjFunc().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteServerObjFunc( Authorization, cur );
		}
	}

	@Override
	public void deleteServerObjFuncByMethCodeVisIdx( ISecureAuthorization Authorization,
		IBusModelPubSchema.CodeVisibilityEnum argCodeVis )
	{
		BusModelBuffServerMethodByMethCodeVisIdxKey key = (BusModelBuffServerMethodByMethCodeVisIdxKey)schema.getBusModelBuffFactory().getFactoryServerMethod().newByMethCodeVisIdxKey();
		key.setRequiredCodeVis( argCodeVis );
		deleteServerObjFuncByMethCodeVisIdx( Authorization, key );
	}

	@Override
	public void deleteServerObjFuncByMethCodeVisIdx( ISecureAuthorization Authorization,
		IBusModelServerMethodByMethCodeVisIdxKey argKey )
	{
		BusModelBuffServerObjFunc cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffServerObjFunc> matchSet = new LinkedList<BusModelBuffServerObjFunc>();
		Iterator<BusModelBuffServerObjFunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffServerObjFunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffServerObjFunc)(schema.getTableServerObjFunc().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteServerObjFunc( Authorization, cur );
		}
	}

	@Override
	public void deleteServerObjFuncByMethTableVisIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argTableId,
		IBusModelPubSchema.CodeVisibilityEnum argCodeVis )
	{
		BusModelBuffServerMethodByMethTableVisIdxKey key = (BusModelBuffServerMethodByMethTableVisIdxKey)schema.getBusModelBuffFactory().getFactoryServerMethod().newByMethTableVisIdxKey();
		key.setRequiredTableId( argTableId );
		key.setRequiredCodeVis( argCodeVis );
		deleteServerObjFuncByMethTableVisIdx( Authorization, key );
	}

	@Override
	public void deleteServerObjFuncByMethTableVisIdx( ISecureAuthorization Authorization,
		IBusModelServerMethodByMethTableVisIdxKey argKey )
	{
		BusModelBuffServerObjFunc cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffServerObjFunc> matchSet = new LinkedList<BusModelBuffServerObjFunc>();
		Iterator<BusModelBuffServerObjFunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffServerObjFunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffServerObjFunc)(schema.getTableServerObjFunc().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteServerObjFunc( Authorization, cur );
		}
	}

	@Override
	public void deleteServerObjFuncByDefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argDefSchemaId )
	{
		BusModelBuffServerMethodByDefSchemaIdxKey key = (BusModelBuffServerMethodByDefSchemaIdxKey)schema.getBusModelBuffFactory().getFactoryServerMethod().newByDefSchemaIdxKey();
		key.setOptionalDefSchemaId( argDefSchemaId );
		deleteServerObjFuncByDefSchemaIdx( Authorization, key );
	}

	@Override
	public void deleteServerObjFuncByDefSchemaIdx( ISecureAuthorization Authorization,
		IBusModelServerMethodByDefSchemaIdxKey argKey )
	{
		BusModelBuffServerObjFunc cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalDefSchemaId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffServerObjFunc> matchSet = new LinkedList<BusModelBuffServerObjFunc>();
		Iterator<BusModelBuffServerObjFunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffServerObjFunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffServerObjFunc)(schema.getTableServerObjFunc().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteServerObjFunc( Authorization, cur );
		}
	}

	@Override
	public void deleteServerObjFuncByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		BusModelBuffServerObjFunc cur;
		LinkedList<BusModelBuffServerObjFunc> matchSet = new LinkedList<BusModelBuffServerObjFunc>();
		Iterator<BusModelBuffServerObjFunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffServerObjFunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffServerObjFunc)(schema.getTableServerObjFunc().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteServerObjFunc( Authorization, cur );
		}
	}

	@Override
	public void deleteServerObjFuncByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argTenantId )
	{
		BusModelBuffScopeByTenantIdxKey key = (BusModelBuffScopeByTenantIdxKey)schema.getBusModelBuffFactory().getFactoryScope().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteServerObjFuncByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteServerObjFuncByTenantIdx( ISecureAuthorization Authorization,
		IBusModelScopeByTenantIdxKey argKey )
	{
		BusModelBuffServerObjFunc cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffServerObjFunc> matchSet = new LinkedList<BusModelBuffServerObjFunc>();
		Iterator<BusModelBuffServerObjFunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffServerObjFunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffServerObjFunc)(schema.getTableServerObjFunc().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteServerObjFunc( Authorization, cur );
		}
	}
}


// Description: Java 25 in-memory RAM DbIO implementation for ServerListFunc.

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
 *	BusModelRamServerListFuncTable in-memory RAM DbIO implementation
 *	for ServerListFunc.
 */
public class BusModelRamServerListFuncTable
	implements IBusModelServerListFuncTable
{
	private IBusModelSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				BusModelBuffServerListFunc > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				BusModelBuffServerListFunc >();
	private Map< BusModelBuffServerListFuncByRetTblIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffServerListFunc >> dictByRetTblIdx
		= new HashMap< BusModelBuffServerListFuncByRetTblIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffServerListFunc >>();

	public BusModelRamServerListFuncTable( IBusModelSchema argSchema ) {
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
	public IBusModelServerListFunc createServerListFunc( ISecureAuthorization Authorization,
		IBusModelServerListFunc iBuff )
	{
		final String S_ProcName = "createServerListFunc";
		
		BusModelBuffServerListFunc Buff = (BusModelBuffServerListFunc)(schema.getTableServerMethod().createServerMethod( Authorization,
			iBuff ));
		$implCommaIJavaOptAtomType$ pkey;
		pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		BusModelBuffServerListFuncByRetTblIdxKey keyRetTblIdx = (BusModelBuffServerListFuncByRetTblIdxKey)schema.getBusModelBuffFactory().getFactoryServerListFunc().newByRetTblIdxKey();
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

		Map< $implCommaIJavaOptAtomType$, BusModelBuffServerListFunc > subdictRetTblIdx;
		if( dictByRetTblIdx.containsKey( keyRetTblIdx ) ) {
			subdictRetTblIdx = dictByRetTblIdx.get( keyRetTblIdx );
		}
		else {
			subdictRetTblIdx = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffServerListFunc >();
			dictByRetTblIdx.put( keyRetTblIdx, subdictRetTblIdx );
		}
		subdictRetTblIdx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IBusModelServerListFunc.CLASS_CODE) {
				BusModelBuffServerListFunc retbuff = ((BusModelBuffServerListFunc)(schema.getBusModelBuffFactory().getFactoryServerListFunc().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IBusModelServerListFunc readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamServerListFunc.readDerived";
		IBusModelServerListFunc buff;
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
	public IBusModelServerListFunc lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamServerListFunc.lockDerived";
		IBusModelServerListFunc buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelServerListFunc[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "BusModelRamServerListFunc.readAllDerived";
		IBusModelServerListFunc[] retList = new IBusModelServerListFunc[ dictByPKey.values().size() ];
		Iterator< BusModelBuffServerListFunc > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IBusModelServerListFunc[] readDerivedByTenantIdx( ISecureAuthorization Authorization,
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
			ArrayList<IBusModelServerListFunc> filteredList = new ArrayList<IBusModelServerListFunc>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelServerListFunc ) ) {
					filteredList.add( (IBusModelServerListFunc)buff );
				}
			}
			return( filteredList.toArray( new IBusModelServerListFunc[0] ) );
		}
	}

	@Override
	public IBusModelServerListFunc readDerivedByUNameIdx( ISecureAuthorization Authorization,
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
		else if( buff instanceof IBusModelServerListFunc ) {
			return( (IBusModelServerListFunc)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IBusModelServerListFunc[] readDerivedByMethTableIdx( ISecureAuthorization Authorization,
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
			ArrayList<IBusModelServerListFunc> filteredList = new ArrayList<IBusModelServerListFunc>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelServerListFunc ) ) {
					filteredList.add( (IBusModelServerListFunc)buff );
				}
			}
			return( filteredList.toArray( new IBusModelServerListFunc[0] ) );
		}
	}

	@Override
	public IBusModelServerListFunc[] readDerivedByMethCodeVisIdx( ISecureAuthorization Authorization,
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
			ArrayList<IBusModelServerListFunc> filteredList = new ArrayList<IBusModelServerListFunc>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelServerListFunc ) ) {
					filteredList.add( (IBusModelServerListFunc)buff );
				}
			}
			return( filteredList.toArray( new IBusModelServerListFunc[0] ) );
		}
	}

	@Override
	public IBusModelServerListFunc[] readDerivedByMethTableVisIdx( ISecureAuthorization Authorization,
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
			ArrayList<IBusModelServerListFunc> filteredList = new ArrayList<IBusModelServerListFunc>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelServerListFunc ) ) {
					filteredList.add( (IBusModelServerListFunc)buff );
				}
			}
			return( filteredList.toArray( new IBusModelServerListFunc[0] ) );
		}
	}

	@Override
	public IBusModelServerListFunc[] readDerivedByDefSchemaIdx( ISecureAuthorization Authorization,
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
			ArrayList<IBusModelServerListFunc> filteredList = new ArrayList<IBusModelServerListFunc>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelServerListFunc ) ) {
					filteredList.add( (IBusModelServerListFunc)buff );
				}
			}
			return( filteredList.toArray( new IBusModelServerListFunc[0] ) );
		}
	}

	@Override
	public IBusModelServerListFunc[] readDerivedByRetTblIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 RetTableId )
	{
		final String S_ProcName = "BusModelRamServerListFunc.readDerivedByRetTblIdx";
		BusModelBuffServerListFuncByRetTblIdxKey key = (BusModelBuffServerListFuncByRetTblIdxKey)schema.getBusModelBuffFactory().getFactoryServerListFunc().newByRetTblIdxKey();

		key.setOptionalRetTableId( RetTableId );
		IBusModelServerListFunc[] recArray;
		if( dictByRetTblIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffServerListFunc > subdictRetTblIdx
				= dictByRetTblIdx.get( key );
			recArray = new IBusModelServerListFunc[ subdictRetTblIdx.size() ];
			Iterator< BusModelBuffServerListFunc > iter = subdictRetTblIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffServerListFunc > subdictRetTblIdx
				= new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffServerListFunc >();
			dictByRetTblIdx.put( key, subdictRetTblIdx );
			recArray = new IBusModelServerListFunc[0];
		}
		return( recArray );
	}

	@Override
	public IBusModelServerListFunc readDerivedByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "BusModelRamScope.readDerivedByIdIdx() ";
		IBusModelServerListFunc buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelServerListFunc readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamServerListFunc.readRec";
		IBusModelServerListFunc buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IBusModelServerListFunc.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelServerListFunc lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IBusModelServerListFunc buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IBusModelServerListFunc.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelServerListFunc[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "BusModelRamServerListFunc.readAllRec";
		IBusModelServerListFunc buff;
		ArrayList<IBusModelServerListFunc> filteredList = new ArrayList<IBusModelServerListFunc>();
		IBusModelServerListFunc[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelServerListFunc.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IBusModelServerListFunc[0] ) );
	}

	@Override
	public IBusModelServerListFunc readRecByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "BusModelRamScope.readRecByIdIdx() ";
		IBusModelServerListFunc buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == IBusModelScope.CLASS_CODE ) ) {
			return( (IBusModelServerListFunc)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IBusModelServerListFunc[] readRecByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TenantId )
	{
		final String S_ProcName = "BusModelRamScope.readRecByTenantIdx() ";
		IBusModelServerListFunc buff;
		ArrayList<IBusModelServerListFunc> filteredList = new ArrayList<IBusModelServerListFunc>();
		IBusModelServerListFunc[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelScope.CLASS_CODE ) ) {
				filteredList.add( (IBusModelServerListFunc)buff );
			}
		}
		return( filteredList.toArray( new IBusModelServerListFunc[0] ) );
	}

	@Override
	public IBusModelServerListFunc readRecByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TableId,
		String Name )
	{
		final String S_ProcName = "BusModelRamServerMethod.readRecByUNameIdx() ";
		IBusModelServerListFunc buff = readDerivedByUNameIdx( Authorization,
			TableId,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IBusModelServerMethod.CLASS_CODE ) ) {
			return( (IBusModelServerListFunc)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IBusModelServerListFunc[] readRecByMethTableIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TableId )
	{
		final String S_ProcName = "BusModelRamServerMethod.readRecByMethTableIdx() ";
		IBusModelServerListFunc buff;
		ArrayList<IBusModelServerListFunc> filteredList = new ArrayList<IBusModelServerListFunc>();
		IBusModelServerListFunc[] buffList = readDerivedByMethTableIdx( Authorization,
			TableId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelServerMethod.CLASS_CODE ) ) {
				filteredList.add( (IBusModelServerListFunc)buff );
			}
		}
		return( filteredList.toArray( new IBusModelServerListFunc[0] ) );
	}

	@Override
	public IBusModelServerListFunc[] readRecByMethCodeVisIdx( ISecureAuthorization Authorization,
		IBusModelPubSchema.CodeVisibilityEnum CodeVis )
	{
		final String S_ProcName = "BusModelRamServerMethod.readRecByMethCodeVisIdx() ";
		IBusModelServerListFunc buff;
		ArrayList<IBusModelServerListFunc> filteredList = new ArrayList<IBusModelServerListFunc>();
		IBusModelServerListFunc[] buffList = readDerivedByMethCodeVisIdx( Authorization,
			CodeVis );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelServerMethod.CLASS_CODE ) ) {
				filteredList.add( (IBusModelServerListFunc)buff );
			}
		}
		return( filteredList.toArray( new IBusModelServerListFunc[0] ) );
	}

	@Override
	public IBusModelServerListFunc[] readRecByMethTableVisIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TableId,
		IBusModelPubSchema.CodeVisibilityEnum CodeVis )
	{
		final String S_ProcName = "BusModelRamServerMethod.readRecByMethTableVisIdx() ";
		IBusModelServerListFunc buff;
		ArrayList<IBusModelServerListFunc> filteredList = new ArrayList<IBusModelServerListFunc>();
		IBusModelServerListFunc[] buffList = readDerivedByMethTableVisIdx( Authorization,
			TableId,
			CodeVis );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelServerMethod.CLASS_CODE ) ) {
				filteredList.add( (IBusModelServerListFunc)buff );
			}
		}
		return( filteredList.toArray( new IBusModelServerListFunc[0] ) );
	}

	@Override
	public IBusModelServerListFunc[] readRecByDefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 DefSchemaId )
	{
		final String S_ProcName = "BusModelRamServerMethod.readRecByDefSchemaIdx() ";
		IBusModelServerListFunc buff;
		ArrayList<IBusModelServerListFunc> filteredList = new ArrayList<IBusModelServerListFunc>();
		IBusModelServerListFunc[] buffList = readDerivedByDefSchemaIdx( Authorization,
			DefSchemaId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelServerMethod.CLASS_CODE ) ) {
				filteredList.add( (IBusModelServerListFunc)buff );
			}
		}
		return( filteredList.toArray( new IBusModelServerListFunc[0] ) );
	}

	@Override
	public IBusModelServerListFunc[] readRecByRetTblIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 RetTableId )
	{
		final String S_ProcName = "BusModelRamServerListFunc.readRecByRetTblIdx() ";
		IBusModelServerListFunc buff;
		ArrayList<IBusModelServerListFunc> filteredList = new ArrayList<IBusModelServerListFunc>();
		IBusModelServerListFunc[] buffList = readDerivedByRetTblIdx( Authorization,
			RetTableId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelServerListFunc.CLASS_CODE ) ) {
				filteredList.add( (IBusModelServerListFunc)buff );
			}
		}
		return( filteredList.toArray( new IBusModelServerListFunc[0] ) );
	}

	public IBusModelServerListFunc updateServerListFunc( ISecureAuthorization Authorization,
		IBusModelServerListFunc iBuff )
	{
		BusModelBuffServerListFunc Buff = (BusModelBuffServerListFunc)(schema.getTableServerMethod().updateServerMethod( Authorization,	iBuff ));
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		BusModelBuffServerListFunc existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateServerListFunc",
				"Existing record not found",
				"Existing record not found",
				"ServerListFunc",
				"ServerListFunc",
				pkey );
		}
		BusModelBuffServerListFuncByRetTblIdxKey existingKeyRetTblIdx = (BusModelBuffServerListFuncByRetTblIdxKey)schema.getBusModelBuffFactory().getFactoryServerListFunc().newByRetTblIdxKey();
		existingKeyRetTblIdx.setOptionalRetTableId( existing.getOptionalRetTableId() );

		BusModelBuffServerListFuncByRetTblIdxKey newKeyRetTblIdx = (BusModelBuffServerListFuncByRetTblIdxKey)schema.getBusModelBuffFactory().getFactoryServerListFunc().newByRetTblIdxKey();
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
						"updateServerListFunc",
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

		Map< $implCommaIJavaOptAtomType$, BusModelBuffServerListFunc > subdict;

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
			subdict = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffServerListFunc >();
			dictByRetTblIdx.put( newKeyRetTblIdx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteServerListFunc( ISecureAuthorization Authorization,
		IBusModelServerListFunc iBuff )
	{
		final String S_ProcName = "BusModelRamServerListFuncTable.deleteServerListFunc() ";
		BusModelBuffServerListFunc Buff = (BusModelBuffServerListFunc)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		BusModelBuffServerListFunc existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteServerListFunc",
				pkey );
		}
		// Short circuit self-referential code to prevent stack overflows
		Object arrCheckParams[] = schema.getTableParam().readDerivedByServerMethodIdx( Authorization,
						existing.getRequiredId() );
		if( arrCheckParams.length > 0 ) {
			schema.getTableParam().deleteParamByServerMethodIdx( Authorization,
						existing.getRequiredId() );
		}
		BusModelBuffServerListFuncByRetTblIdxKey keyRetTblIdx = (BusModelBuffServerListFuncByRetTblIdxKey)schema.getBusModelBuffFactory().getFactoryServerListFunc().newByRetTblIdxKey();
		keyRetTblIdx.setOptionalRetTableId( existing.getOptionalRetTableId() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, BusModelBuffServerListFunc > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByRetTblIdx.get( keyRetTblIdx );
		subdict.remove( pkey );

		schema.getTableServerMethod().deleteServerMethod( Authorization,
			Buff );
	}
	@Override
	public void deleteServerListFuncByRetTblIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argRetTableId )
	{
		BusModelBuffServerListFuncByRetTblIdxKey key = (BusModelBuffServerListFuncByRetTblIdxKey)schema.getBusModelBuffFactory().getFactoryServerListFunc().newByRetTblIdxKey();
		key.setOptionalRetTableId( argRetTableId );
		deleteServerListFuncByRetTblIdx( Authorization, key );
	}

	@Override
	public void deleteServerListFuncByRetTblIdx( ISecureAuthorization Authorization,
		IBusModelServerListFuncByRetTblIdxKey argKey )
	{
		BusModelBuffServerListFunc cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalRetTableId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffServerListFunc> matchSet = new LinkedList<BusModelBuffServerListFunc>();
		Iterator<BusModelBuffServerListFunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffServerListFunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffServerListFunc)(schema.getTableServerListFunc().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteServerListFunc( Authorization, cur );
		}
	}

	@Override
	public void deleteServerListFuncByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argTableId,
		String argName )
	{
		BusModelBuffServerMethodByUNameIdxKey key = (BusModelBuffServerMethodByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryServerMethod().newByUNameIdxKey();
		key.setRequiredTableId( argTableId );
		key.setRequiredName( argName );
		deleteServerListFuncByUNameIdx( Authorization, key );
	}

	@Override
	public void deleteServerListFuncByUNameIdx( ISecureAuthorization Authorization,
		IBusModelServerMethodByUNameIdxKey argKey )
	{
		BusModelBuffServerListFunc cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffServerListFunc> matchSet = new LinkedList<BusModelBuffServerListFunc>();
		Iterator<BusModelBuffServerListFunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffServerListFunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffServerListFunc)(schema.getTableServerListFunc().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteServerListFunc( Authorization, cur );
		}
	}

	@Override
	public void deleteServerListFuncByMethTableIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argTableId )
	{
		BusModelBuffServerMethodByMethTableIdxKey key = (BusModelBuffServerMethodByMethTableIdxKey)schema.getBusModelBuffFactory().getFactoryServerMethod().newByMethTableIdxKey();
		key.setRequiredTableId( argTableId );
		deleteServerListFuncByMethTableIdx( Authorization, key );
	}

	@Override
	public void deleteServerListFuncByMethTableIdx( ISecureAuthorization Authorization,
		IBusModelServerMethodByMethTableIdxKey argKey )
	{
		BusModelBuffServerListFunc cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffServerListFunc> matchSet = new LinkedList<BusModelBuffServerListFunc>();
		Iterator<BusModelBuffServerListFunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffServerListFunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffServerListFunc)(schema.getTableServerListFunc().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteServerListFunc( Authorization, cur );
		}
	}

	@Override
	public void deleteServerListFuncByMethCodeVisIdx( ISecureAuthorization Authorization,
		IBusModelPubSchema.CodeVisibilityEnum argCodeVis )
	{
		BusModelBuffServerMethodByMethCodeVisIdxKey key = (BusModelBuffServerMethodByMethCodeVisIdxKey)schema.getBusModelBuffFactory().getFactoryServerMethod().newByMethCodeVisIdxKey();
		key.setRequiredCodeVis( argCodeVis );
		deleteServerListFuncByMethCodeVisIdx( Authorization, key );
	}

	@Override
	public void deleteServerListFuncByMethCodeVisIdx( ISecureAuthorization Authorization,
		IBusModelServerMethodByMethCodeVisIdxKey argKey )
	{
		BusModelBuffServerListFunc cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffServerListFunc> matchSet = new LinkedList<BusModelBuffServerListFunc>();
		Iterator<BusModelBuffServerListFunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffServerListFunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffServerListFunc)(schema.getTableServerListFunc().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteServerListFunc( Authorization, cur );
		}
	}

	@Override
	public void deleteServerListFuncByMethTableVisIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argTableId,
		IBusModelPubSchema.CodeVisibilityEnum argCodeVis )
	{
		BusModelBuffServerMethodByMethTableVisIdxKey key = (BusModelBuffServerMethodByMethTableVisIdxKey)schema.getBusModelBuffFactory().getFactoryServerMethod().newByMethTableVisIdxKey();
		key.setRequiredTableId( argTableId );
		key.setRequiredCodeVis( argCodeVis );
		deleteServerListFuncByMethTableVisIdx( Authorization, key );
	}

	@Override
	public void deleteServerListFuncByMethTableVisIdx( ISecureAuthorization Authorization,
		IBusModelServerMethodByMethTableVisIdxKey argKey )
	{
		BusModelBuffServerListFunc cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffServerListFunc> matchSet = new LinkedList<BusModelBuffServerListFunc>();
		Iterator<BusModelBuffServerListFunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffServerListFunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffServerListFunc)(schema.getTableServerListFunc().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteServerListFunc( Authorization, cur );
		}
	}

	@Override
	public void deleteServerListFuncByDefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argDefSchemaId )
	{
		BusModelBuffServerMethodByDefSchemaIdxKey key = (BusModelBuffServerMethodByDefSchemaIdxKey)schema.getBusModelBuffFactory().getFactoryServerMethod().newByDefSchemaIdxKey();
		key.setOptionalDefSchemaId( argDefSchemaId );
		deleteServerListFuncByDefSchemaIdx( Authorization, key );
	}

	@Override
	public void deleteServerListFuncByDefSchemaIdx( ISecureAuthorization Authorization,
		IBusModelServerMethodByDefSchemaIdxKey argKey )
	{
		BusModelBuffServerListFunc cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalDefSchemaId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffServerListFunc> matchSet = new LinkedList<BusModelBuffServerListFunc>();
		Iterator<BusModelBuffServerListFunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffServerListFunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffServerListFunc)(schema.getTableServerListFunc().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteServerListFunc( Authorization, cur );
		}
	}

	@Override
	public void deleteServerListFuncByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		BusModelBuffServerListFunc cur;
		LinkedList<BusModelBuffServerListFunc> matchSet = new LinkedList<BusModelBuffServerListFunc>();
		Iterator<BusModelBuffServerListFunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffServerListFunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffServerListFunc)(schema.getTableServerListFunc().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteServerListFunc( Authorization, cur );
		}
	}

	@Override
	public void deleteServerListFuncByTenantIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argTenantId )
	{
		BusModelBuffScopeByTenantIdxKey key = (BusModelBuffScopeByTenantIdxKey)schema.getBusModelBuffFactory().getFactoryScope().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteServerListFuncByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteServerListFuncByTenantIdx( ISecureAuthorization Authorization,
		IBusModelScopeByTenantIdxKey argKey )
	{
		BusModelBuffServerListFunc cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffServerListFunc> matchSet = new LinkedList<BusModelBuffServerListFunc>();
		Iterator<BusModelBuffServerListFunc> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffServerListFunc> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffServerListFunc)(schema.getTableServerListFunc().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteServerListFunc( Authorization, cur );
		}
	}
}

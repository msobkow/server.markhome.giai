
// Description: Java 25 in-memory RAM DbIO implementation for TableTweak.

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
 *	BusModelRamTableTweakTable in-memory RAM DbIO implementation
 *	for TableTweak.
 */
public class BusModelRamTableTweakTable
	implements IBusModelTableTweakTable
{
	private IBusModelSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				BusModelBuffTableTweak > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				BusModelBuffTableTweak >();
	private Map< BusModelBuffTableTweakByTableIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffTableTweak >> dictByTableIdx
		= new HashMap< BusModelBuffTableTweakByTableIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					BusModelBuffTableTweak >>();

	public BusModelRamTableTweakTable( IBusModelSchema argSchema ) {
		schema = argSchema;
	}

	public BusModelBuffTweak ensureRec(IBusModelTweak rec) {
		if (rec == null) {
			return( null );
		}
		else {
			return (((BusModelBuffTweakFactoryService)(schema.getBusModelBuffFactory().getFactoryTweak())).ensureRec(rec));
		}
	}

	@Override
	public IBusModelTableTweak createTableTweak( ISecureAuthorization Authorization,
		IBusModelTableTweak iBuff )
	{
		final String S_ProcName = "createTableTweak";
		
		BusModelBuffTableTweak Buff = (BusModelBuffTableTweak)(schema.getTableTweak().createTweak( Authorization,
			iBuff ));
		$implCommaIJavaOptAtomType$ pkey;
		pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		BusModelBuffTableTweakByTableIdxKey keyTableIdx = (BusModelBuffTableTweakByTableIdxKey)schema.getBusModelBuffFactory().getFactoryTableTweak().newByTableIdxKey();
		keyTableIdx.setRequiredTableId( Buff.getRequiredTableId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableTweak().readDerivedByIdIdx( Authorization,
						Buff.getRequiredId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"Tweak",
						"Tweak",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableTable().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTableId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"Table",
						"Table",
						"Table",
						"Table",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, BusModelBuffTableTweak > subdictTableIdx;
		if( dictByTableIdx.containsKey( keyTableIdx ) ) {
			subdictTableIdx = dictByTableIdx.get( keyTableIdx );
		}
		else {
			subdictTableIdx = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffTableTweak >();
			dictByTableIdx.put( keyTableIdx, subdictTableIdx );
		}
		subdictTableIdx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IBusModelTableTweak.CLASS_CODE) {
				BusModelBuffTableTweak retbuff = ((BusModelBuffTableTweak)(schema.getBusModelBuffFactory().getFactoryTableTweak().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IBusModelTableTweak readDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamTableTweak.readDerived";
		IBusModelTableTweak buff;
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
	public IBusModelTableTweak lockDerived( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamTableTweak.lockDerived";
		IBusModelTableTweak buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelTableTweak[] readAllDerived( ISecureAuthorization Authorization ) {
		final String S_ProcName = "BusModelRamTableTweak.readAllDerived";
		IBusModelTableTweak[] retList = new IBusModelTableTweak[ dictByPKey.values().size() ];
		Iterator< BusModelBuffTableTweak > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IBusModelTableTweak readDerivedByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 ScopeId,
		String Name )
	{
		final String S_ProcName = "BusModelRamTweak.readDerivedByUNameIdx";
		IBusModelTweak buff = schema.getTableTweak().readDerivedByUNameIdx( Authorization,
			ScopeId,
			Name );
		if( buff == null ) {
			return( null );
		}
		else if( buff instanceof IBusModelTableTweak ) {
			return( (IBusModelTableTweak)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IBusModelTableTweak[] readDerivedByValTentIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TenantId )
	{
		final String S_ProcName = "BusModelRamTweak.readDerivedByValTentIdx";
		IBusModelTweak buffList[] = schema.getTableTweak().readDerivedByValTentIdx( Authorization,
			TenantId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IBusModelTweak buff;
			ArrayList<IBusModelTableTweak> filteredList = new ArrayList<IBusModelTableTweak>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelTableTweak ) ) {
					filteredList.add( (IBusModelTableTweak)buff );
				}
			}
			return( filteredList.toArray( new IBusModelTableTweak[0] ) );
		}
	}

	@Override
	public IBusModelTableTweak[] readDerivedByScopeIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 ScopeId )
	{
		final String S_ProcName = "BusModelRamTweak.readDerivedByScopeIdx";
		IBusModelTweak buffList[] = schema.getTableTweak().readDerivedByScopeIdx( Authorization,
			ScopeId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IBusModelTweak buff;
			ArrayList<IBusModelTableTweak> filteredList = new ArrayList<IBusModelTableTweak>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelTableTweak ) ) {
					filteredList.add( (IBusModelTableTweak)buff );
				}
			}
			return( filteredList.toArray( new IBusModelTableTweak[0] ) );
		}
	}

	@Override
	public IBusModelTableTweak[] readDerivedByDefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 DefSchemaId )
	{
		final String S_ProcName = "BusModelRamTweak.readDerivedByDefSchemaIdx";
		IBusModelTweak buffList[] = schema.getTableTweak().readDerivedByDefSchemaIdx( Authorization,
			DefSchemaId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IBusModelTweak buff;
			ArrayList<IBusModelTableTweak> filteredList = new ArrayList<IBusModelTableTweak>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IBusModelTableTweak ) ) {
					filteredList.add( (IBusModelTableTweak)buff );
				}
			}
			return( filteredList.toArray( new IBusModelTableTweak[0] ) );
		}
	}

	@Override
	public IBusModelTableTweak readDerivedByUDefIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TenantId,
		ICFKeyHash384 ScopeId,
		ICFKeyHash384 DefSchemaTenantId,
		ICFKeyHash384 DefSchemaId,
		String Name )
	{
		final String S_ProcName = "BusModelRamTweak.readDerivedByUDefIdx";
		IBusModelTweak buff = schema.getTableTweak().readDerivedByUDefIdx( Authorization,
			TenantId,
			ScopeId,
			DefSchemaTenantId,
			DefSchemaId,
			Name );
		if( buff == null ) {
			return( null );
		}
		else if( buff instanceof IBusModelTableTweak ) {
			return( (IBusModelTableTweak)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IBusModelTableTweak[] readDerivedByTableIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TableId )
	{
		final String S_ProcName = "BusModelRamTableTweak.readDerivedByTableIdx";
		BusModelBuffTableTweakByTableIdxKey key = (BusModelBuffTableTweakByTableIdxKey)schema.getBusModelBuffFactory().getFactoryTableTweak().newByTableIdxKey();

		key.setRequiredTableId( TableId );
		IBusModelTableTweak[] recArray;
		if( dictByTableIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffTableTweak > subdictTableIdx
				= dictByTableIdx.get( key );
			recArray = new IBusModelTableTweak[ subdictTableIdx.size() ];
			Iterator< BusModelBuffTableTweak > iter = subdictTableIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, BusModelBuffTableTweak > subdictTableIdx
				= new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffTableTweak >();
			dictByTableIdx.put( key, subdictTableIdx );
			recArray = new IBusModelTableTweak[0];
		}
		return( recArray );
	}

	@Override
	public IBusModelTableTweak readDerivedByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "BusModelRamTweak.readDerivedByIdIdx() ";
		IBusModelTableTweak buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelTableTweak readRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "BusModelRamTableTweak.readRec";
		IBusModelTableTweak buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IBusModelTableTweak.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelTableTweak lockRec( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IBusModelTableTweak buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IBusModelTableTweak.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IBusModelTableTweak[] readAllRec( ISecureAuthorization Authorization )
	{
		final String S_ProcName = "BusModelRamTableTweak.readAllRec";
		IBusModelTableTweak buff;
		ArrayList<IBusModelTableTweak> filteredList = new ArrayList<IBusModelTableTweak>();
		IBusModelTableTweak[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelTableTweak.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IBusModelTableTweak[0] ) );
	}

	@Override
	public IBusModelTableTweak readRecByIdIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 Id )
	{
		final String S_ProcName = "BusModelRamTweak.readRecByIdIdx() ";
		IBusModelTableTweak buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == IBusModelTweak.CLASS_CODE ) ) {
			return( (IBusModelTableTweak)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IBusModelTableTweak readRecByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 ScopeId,
		String Name )
	{
		final String S_ProcName = "BusModelRamTweak.readRecByUNameIdx() ";
		IBusModelTableTweak buff = readDerivedByUNameIdx( Authorization,
			ScopeId,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IBusModelTweak.CLASS_CODE ) ) {
			return( (IBusModelTableTweak)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IBusModelTableTweak[] readRecByValTentIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TenantId )
	{
		final String S_ProcName = "BusModelRamTweak.readRecByValTentIdx() ";
		IBusModelTableTweak buff;
		ArrayList<IBusModelTableTweak> filteredList = new ArrayList<IBusModelTableTweak>();
		IBusModelTableTweak[] buffList = readDerivedByValTentIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelTweak.CLASS_CODE ) ) {
				filteredList.add( (IBusModelTableTweak)buff );
			}
		}
		return( filteredList.toArray( new IBusModelTableTweak[0] ) );
	}

	@Override
	public IBusModelTableTweak[] readRecByScopeIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 ScopeId )
	{
		final String S_ProcName = "BusModelRamTweak.readRecByScopeIdx() ";
		IBusModelTableTweak buff;
		ArrayList<IBusModelTableTweak> filteredList = new ArrayList<IBusModelTableTweak>();
		IBusModelTableTweak[] buffList = readDerivedByScopeIdx( Authorization,
			ScopeId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelTweak.CLASS_CODE ) ) {
				filteredList.add( (IBusModelTableTweak)buff );
			}
		}
		return( filteredList.toArray( new IBusModelTableTweak[0] ) );
	}

	@Override
	public IBusModelTableTweak[] readRecByDefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 DefSchemaId )
	{
		final String S_ProcName = "BusModelRamTweak.readRecByDefSchemaIdx() ";
		IBusModelTableTweak buff;
		ArrayList<IBusModelTableTweak> filteredList = new ArrayList<IBusModelTableTweak>();
		IBusModelTableTweak[] buffList = readDerivedByDefSchemaIdx( Authorization,
			DefSchemaId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelTweak.CLASS_CODE ) ) {
				filteredList.add( (IBusModelTableTweak)buff );
			}
		}
		return( filteredList.toArray( new IBusModelTableTweak[0] ) );
	}

	@Override
	public IBusModelTableTweak readRecByUDefIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TenantId,
		ICFKeyHash384 ScopeId,
		ICFKeyHash384 DefSchemaTenantId,
		ICFKeyHash384 DefSchemaId,
		String Name )
	{
		final String S_ProcName = "BusModelRamTweak.readRecByUDefIdx() ";
		IBusModelTableTweak buff = readDerivedByUDefIdx( Authorization,
			TenantId,
			ScopeId,
			DefSchemaTenantId,
			DefSchemaId,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IBusModelTweak.CLASS_CODE ) ) {
			return( (IBusModelTableTweak)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IBusModelTableTweak[] readRecByTableIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 TableId )
	{
		final String S_ProcName = "BusModelRamTableTweak.readRecByTableIdx() ";
		IBusModelTableTweak buff;
		ArrayList<IBusModelTableTweak> filteredList = new ArrayList<IBusModelTableTweak>();
		IBusModelTableTweak[] buffList = readDerivedByTableIdx( Authorization,
			TableId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IBusModelTableTweak.CLASS_CODE ) ) {
				filteredList.add( (IBusModelTableTweak)buff );
			}
		}
		return( filteredList.toArray( new IBusModelTableTweak[0] ) );
	}

	public IBusModelTableTweak updateTableTweak( ISecureAuthorization Authorization,
		IBusModelTableTweak iBuff )
	{
		BusModelBuffTableTweak Buff = (BusModelBuffTableTweak)(schema.getTableTweak().updateTweak( Authorization,	iBuff ));
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		BusModelBuffTableTweak existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateTableTweak",
				"Existing record not found",
				"Existing record not found",
				"TableTweak",
				"TableTweak",
				pkey );
		}
		BusModelBuffTableTweakByTableIdxKey existingKeyTableIdx = (BusModelBuffTableTweakByTableIdxKey)schema.getBusModelBuffFactory().getFactoryTableTweak().newByTableIdxKey();
		existingKeyTableIdx.setRequiredTableId( existing.getRequiredTableId() );

		BusModelBuffTableTweakByTableIdxKey newKeyTableIdx = (BusModelBuffTableTweakByTableIdxKey)schema.getBusModelBuffFactory().getFactoryTableTweak().newByTableIdxKey();
		newKeyTableIdx.setRequiredTableId( Buff.getRequiredTableId() );

		// Check unique indexes

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableTweak().readDerivedByIdIdx( Authorization,
						Buff.getRequiredId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateTableTweak",
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"Tweak",
						"Tweak",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableTable().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTableId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateTableTweak",
						"Container",
						"Container",
						"Table",
						"Table",
						"Table",
						"Table",
						null );
				}
			}
		}

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, BusModelBuffTableTweak > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByTableIdx.get( existingKeyTableIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByTableIdx.containsKey( newKeyTableIdx ) ) {
			subdict = dictByTableIdx.get( newKeyTableIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, BusModelBuffTableTweak >();
			dictByTableIdx.put( newKeyTableIdx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteTableTweak( ISecureAuthorization Authorization,
		IBusModelTableTweak iBuff )
	{
		final String S_ProcName = "BusModelRamTableTweakTable.deleteTableTweak() ";
		BusModelBuffTableTweak Buff = (BusModelBuffTableTweak)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		BusModelBuffTableTweak existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteTableTweak",
				pkey );
		}
		BusModelBuffTableTweakByTableIdxKey keyTableIdx = (BusModelBuffTableTweakByTableIdxKey)schema.getBusModelBuffFactory().getFactoryTableTweak().newByTableIdxKey();
		keyTableIdx.setRequiredTableId( existing.getRequiredTableId() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, BusModelBuffTableTweak > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByTableIdx.get( keyTableIdx );
		subdict.remove( pkey );

		schema.getTableTweak().deleteTweak( Authorization,
			Buff );
	}
	@Override
	public void deleteTableTweakByTableIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argTableId )
	{
		BusModelBuffTableTweakByTableIdxKey key = (BusModelBuffTableTweakByTableIdxKey)schema.getBusModelBuffFactory().getFactoryTableTweak().newByTableIdxKey();
		key.setRequiredTableId( argTableId );
		deleteTableTweakByTableIdx( Authorization, key );
	}

	@Override
	public void deleteTableTweakByTableIdx( ISecureAuthorization Authorization,
		IBusModelTableTweakByTableIdxKey argKey )
	{
		BusModelBuffTableTweak cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffTableTweak> matchSet = new LinkedList<BusModelBuffTableTweak>();
		Iterator<BusModelBuffTableTweak> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffTableTweak> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffTableTweak)(schema.getTableTableTweak().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTableTweak( Authorization, cur );
		}
	}

	@Override
	public void deleteTableTweakByIdIdx( ISecureAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		BusModelBuffTableTweak cur;
		LinkedList<BusModelBuffTableTweak> matchSet = new LinkedList<BusModelBuffTableTweak>();
		Iterator<BusModelBuffTableTweak> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffTableTweak> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffTableTweak)(schema.getTableTableTweak().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTableTweak( Authorization, cur );
		}
	}

	@Override
	public void deleteTableTweakByUNameIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argScopeId,
		String argName )
	{
		BusModelBuffTweakByUNameIdxKey key = (BusModelBuffTweakByUNameIdxKey)schema.getBusModelBuffFactory().getFactoryTweak().newByUNameIdxKey();
		key.setRequiredScopeId( argScopeId );
		key.setRequiredName( argName );
		deleteTableTweakByUNameIdx( Authorization, key );
	}

	@Override
	public void deleteTableTweakByUNameIdx( ISecureAuthorization Authorization,
		IBusModelTweakByUNameIdxKey argKey )
	{
		BusModelBuffTableTweak cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffTableTweak> matchSet = new LinkedList<BusModelBuffTableTweak>();
		Iterator<BusModelBuffTableTweak> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffTableTweak> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffTableTweak)(schema.getTableTableTweak().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTableTweak( Authorization, cur );
		}
	}

	@Override
	public void deleteTableTweakByValTentIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argTenantId )
	{
		BusModelBuffTweakByValTentIdxKey key = (BusModelBuffTweakByValTentIdxKey)schema.getBusModelBuffFactory().getFactoryTweak().newByValTentIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteTableTweakByValTentIdx( Authorization, key );
	}

	@Override
	public void deleteTableTweakByValTentIdx( ISecureAuthorization Authorization,
		IBusModelTweakByValTentIdxKey argKey )
	{
		BusModelBuffTableTweak cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffTableTweak> matchSet = new LinkedList<BusModelBuffTableTweak>();
		Iterator<BusModelBuffTableTweak> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffTableTweak> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffTableTweak)(schema.getTableTableTweak().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTableTweak( Authorization, cur );
		}
	}

	@Override
	public void deleteTableTweakByScopeIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argScopeId )
	{
		BusModelBuffTweakByScopeIdxKey key = (BusModelBuffTweakByScopeIdxKey)schema.getBusModelBuffFactory().getFactoryTweak().newByScopeIdxKey();
		key.setRequiredScopeId( argScopeId );
		deleteTableTweakByScopeIdx( Authorization, key );
	}

	@Override
	public void deleteTableTweakByScopeIdx( ISecureAuthorization Authorization,
		IBusModelTweakByScopeIdxKey argKey )
	{
		BusModelBuffTableTweak cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffTableTweak> matchSet = new LinkedList<BusModelBuffTableTweak>();
		Iterator<BusModelBuffTableTweak> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffTableTweak> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffTableTweak)(schema.getTableTableTweak().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTableTweak( Authorization, cur );
		}
	}

	@Override
	public void deleteTableTweakByDefSchemaIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argDefSchemaId )
	{
		BusModelBuffTweakByDefSchemaIdxKey key = (BusModelBuffTweakByDefSchemaIdxKey)schema.getBusModelBuffFactory().getFactoryTweak().newByDefSchemaIdxKey();
		key.setOptionalDefSchemaId( argDefSchemaId );
		deleteTableTweakByDefSchemaIdx( Authorization, key );
	}

	@Override
	public void deleteTableTweakByDefSchemaIdx( ISecureAuthorization Authorization,
		IBusModelTweakByDefSchemaIdxKey argKey )
	{
		BusModelBuffTableTweak cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalDefSchemaId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffTableTweak> matchSet = new LinkedList<BusModelBuffTableTweak>();
		Iterator<BusModelBuffTableTweak> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffTableTweak> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffTableTweak)(schema.getTableTableTweak().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTableTweak( Authorization, cur );
		}
	}

	@Override
	public void deleteTableTweakByUDefIdx( ISecureAuthorization Authorization,
		ICFKeyHash384 argTenantId,
		ICFKeyHash384 argScopeId,
		ICFKeyHash384 argDefSchemaTenantId,
		ICFKeyHash384 argDefSchemaId,
		String argName )
	{
		BusModelBuffTweakByUDefIdxKey key = (BusModelBuffTweakByUDefIdxKey)schema.getBusModelBuffFactory().getFactoryTweak().newByUDefIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredScopeId( argScopeId );
		key.setOptionalDefSchemaTenantId( argDefSchemaTenantId );
		key.setOptionalDefSchemaId( argDefSchemaId );
		key.setRequiredName( argName );
		deleteTableTweakByUDefIdx( Authorization, key );
	}

	@Override
	public void deleteTableTweakByUDefIdx( ISecureAuthorization Authorization,
		IBusModelTweakByUDefIdxKey argKey )
	{
		BusModelBuffTableTweak cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( argKey.getOptionalDefSchemaTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalDefSchemaId() != null ) {
			anyNotNull = true;
		}
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<BusModelBuffTableTweak> matchSet = new LinkedList<BusModelBuffTableTweak>();
		Iterator<BusModelBuffTableTweak> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<BusModelBuffTableTweak> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (BusModelBuffTableTweak)(schema.getTableTableTweak().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTableTweak( Authorization, cur );
		}
	}
}

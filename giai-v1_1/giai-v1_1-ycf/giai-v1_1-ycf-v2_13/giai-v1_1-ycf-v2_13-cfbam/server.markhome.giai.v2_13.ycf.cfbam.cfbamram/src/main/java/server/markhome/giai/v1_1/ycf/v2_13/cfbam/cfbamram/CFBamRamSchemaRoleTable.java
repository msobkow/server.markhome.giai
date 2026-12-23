/*
 *	server.markhome.giai.v1_1.ycf.v2_13.cfbam.cfbamram - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 2.13 Business Application Model Generated RAM Storage Implementation
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mail:mark.sobkow@gmail.com)
 *
 *	LICENSE INFORMATION
 *
 *	The GiAI 1.1 Yorkton Code Fractal 2.13 Business Application Model Generated RAM Storage Implementation source code components are Licensed under the GiAI Ethical General Public License,
 *	Version 1.1 or later, or under a GiAI Ethical Commercial License, Version 1.1 or later (see samples for details about what capabilties each Commercial License grants.)
 *	To purchase GiAI 1.1 Ethical Commercial Licenses, contact Mark Stephen Sobkow at mail:mark.sobkow@gmail.com and negotiate terms to cover your legal requirements for your product and
 *	tool development plans, arrange payment using Canadian legal currency transfer facilities, and receive your customized Commercial License granting permission to extend, enhance, and
 *	possibly modify the licensed code.  The specific terms of the Commercial License grants are negotiated on a per-client basis.
 *
 *	GiAI 1.1 Yorkton Code Fractal 2.13 Business Application Model Generated RAM Storage Implementation is an "ethical" projects because all of the source code requires that users,
 *	developers, integrators, or distributors of any kind that rely on this code base must comply with International Human Rights Treaties as signed on to by Canada and interpreted by
 *	our Supreme Court of Canada, usually through Canadian Charter of Rights cases.  The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements
 *	and Supreme Court interpretations, it provides solid guarantees of mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property,
 *	the right to make political and religious choices as you see fit, and to expect to be treated with a modicum of courtesy in public.  These rights don't just apply to Canadian Citizens,
 *	but to anybody who is in Canada that is a Human Being regardless of race, creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme Court of Canada rulings
 *	is that the GiAI Ethical licenses DO NOT recognize the use of the "Notwithstanding Clause" of the Canadian Constitution to override the HUMAN RIGHTS guaranteed by the Canadian
 *	Charter of Rights. Human Rights are endemic to being a human being and may NOT be overridden nor taken away at the stroke of a pen by any level of government in Canada or elsewhere.
 *
 *	No exceptions.
 *
 *	Our Human Rights are a key aspect of what it means to be Canadian.
 *
 *	Because the key technologies of GiAI are licensed under Ethical GPL and Ethical LGPL terms, only civilized nations that respect human rights as described by the Canadian
 *	Charter of Rights and interpreted by the Canadian Supreme Court are allowed access to the GiAI technology. If your nation is guilty of war crimes, genocide, invading other
 *	nations, assaulting other nations physically, psychologically, or financially, or any other similar violation of the fundamental human right to life and the pursuit of a
 *	happy, secure, safe environment to enjoy it in, you are denied access until such time as you can demonstrate consistently civilized behaviour and that the systemic Human
 *	Rights Issues with your Nation, State, Territory, Province, District, or Region have been addressed and will not recur. Until such time as the issues have been addressed,
 *	no business, organization, group, department, government, agency, or other legal entity within the boundaries of the affected legal domain has the authority to leverage
 *	or even possess GiAI technology.
 *
 *
 *	COMMERCIAL LICENSE OPTIONS
 *
 *	In the event that you purchase an Ethical Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate International
 *	or Canadian Legal Restrictions on Software Development and Deployment, or if your nation, state, province, or territory violates human rights as described above. An
 *	Ethical Development License grants the right to leverage the GiAI technology on internal projects, usually with internal modifications and changes made to suit the
 *	business environment of the client, but not to deploy or expose the software so implemented for use by external agents of any capacity to the organization. Only
 *	direct employees of the organization may even use the resulting software.
 *
 *	In the event that you purchase an Ethical Commercial Deployment License, you are granted the rights of an Ethical Commercial Development License, and additionally granted
 *	the right to distribute unmodified GiAI code that your application needs so that the general public can access and use your application and code base, including any
 *	organizational or business partners that you may have.
 *
 *	In the event that you purchase an Ethical Commercial Distribution License, you are granted the rights of an Ethical Commercial Deployment License, and additionally
 *	granted the right to distribute GiAI code that has been customized and modified for your application needs so that the general public can access and use your application
 *	and code base.
 *
 *	In the event that you purchase an Ethical Transferrable Commercial License, you are granted the rights of an Ethical Commercial Distribution License, and additionally
 *	granted the rights to transfer your to transfer your Ethical Commercial Distribution License and Code Based to another entity of the same or smaller scope and scale of
 *	service provisioning, divesting yourself of the asset (presumably at a profit to the organization.) If the transferee serves a larger community or is a larger organization,
 *	the terms of the license have to be renegotiated and adjusted accordingly.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the License or
 *	Commercial License applicable to the source code files in question.
 *
 *	The GiAI Ethical Library General Public License, Version 1.1, the GiAI Ethical General Public License, Version 1.1, and the Samples of the GiAI Commercial License permission
 *	grants, Version 1.1 are available at the following URL.  You should also have received samples of the various GiAI licenses with this module of application code or
 *	driver data as applicable to the module and/or sub-elements of the module.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-Library-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Development-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Deployment-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Distribution-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Transferrable-Ethical-Commercial-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-GPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-LGPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/APACHE-2.0-License.txt
 *
 *	You may obtain copies of the General Public License and Library General Public License at the following URL if copies have not been included with this source code module:
 *
 *	    http://gnu.org/
 *
 *	You may obtain copies of the Apache License URL if copies have not been included with this source code module:
 *
 *	    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mail:mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: LicenseRef-GiAI-1.1-Ethical-General-Public-License
 */

package server.markhome.giai.v1_1.ycf.v2_13.cfbam.cfbamram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binary.Base64;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.xml.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfsec.cfsec.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfint.cfint.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfbam.cfbam.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfbam.cfbamobj.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfsec.cfsecobj.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfint.cfintobj.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfbam.cfbamobj.*;

/*
 *	CFBamRamSchemaRoleTable in-memory RAM DbIO implementation
 *	for SchemaRole.
 */
public class CFBamRamSchemaRoleTable
	implements ICFBamSchemaRoleTable
{
	private ICFBamSchema schema;
	private Map< CFBamRoleDefPKey,
				CFBamSchemaRoleBuff > dictByPKey
		= new HashMap< CFBamRoleDefPKey,
				CFBamSchemaRoleBuff >();
	private Map< CFBamSchemaRoleBySchemaIdxKey,
				Map< CFBamRoleDefPKey,
					CFBamSchemaRoleBuff >> dictBySchemaIdx
		= new HashMap< CFBamSchemaRoleBySchemaIdxKey,
				Map< CFBamRoleDefPKey,
					CFBamSchemaRoleBuff >>();
	private Map< CFBamSchemaRoleByRoleScopeIdxKey,
				Map< CFBamRoleDefPKey,
					CFBamSchemaRoleBuff >> dictByRoleScopeIdx
		= new HashMap< CFBamSchemaRoleByRoleScopeIdxKey,
				Map< CFBamRoleDefPKey,
					CFBamSchemaRoleBuff >>();
	private Map< CFBamSchemaRoleBySchRoleScpIdxKey,
				Map< CFBamRoleDefPKey,
					CFBamSchemaRoleBuff >> dictBySchRoleScpIdx
		= new HashMap< CFBamSchemaRoleBySchRoleScpIdxKey,
				Map< CFBamRoleDefPKey,
					CFBamSchemaRoleBuff >>();

	public CFBamRamSchemaRoleTable( ICFBamSchema argSchema ) {
		schema = argSchema;
	}

	public void createSchemaRole( CFSecAuthorization Authorization,
		CFBamSchemaRoleBuff Buff )
	{
		final String S_ProcName = "createSchemaRole";
		schema.getTableRoleDef().createRoleDef( Authorization,
			Buff );
		CFBamRoleDefPKey pkey = schema.getFactoryRoleDef().newPKey();
		pkey.setClassCode( Buff.getClassCode() );
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredId( Buff.getRequiredId() );
		CFBamSchemaRoleBySchemaIdxKey keySchemaIdx = schema.getFactorySchemaRole().newSchemaIdxKey();
		keySchemaIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keySchemaIdx.setRequiredSchemaDefId( Buff.getRequiredSchemaDefId() );

		CFBamSchemaRoleByRoleScopeIdxKey keyRoleScopeIdx = schema.getFactorySchemaRole().newRoleScopeIdxKey();
		keyRoleScopeIdx.setRequiredRoleScope( Buff.getRequiredRoleScope() );

		CFBamSchemaRoleBySchRoleScpIdxKey keySchRoleScpIdx = schema.getFactorySchemaRole().newSchRoleScpIdxKey();
		keySchRoleScpIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keySchRoleScpIdx.setRequiredSchemaDefId( Buff.getRequiredSchemaDefId() );
		keySchRoleScpIdx.setRequiredRoleScope( Buff.getRequiredRoleScope() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFLibPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableRoleDef().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						S_ProcName,
						"Superclass",
						"SuperClass",
						"RoleDef",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableSchemaDef().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredSchemaDefId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Schema",
						"SchemaDef",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< CFBamRoleDefPKey, CFBamSchemaRoleBuff > subdictSchemaIdx;
		if( dictBySchemaIdx.containsKey( keySchemaIdx ) ) {
			subdictSchemaIdx = dictBySchemaIdx.get( keySchemaIdx );
		}
		else {
			subdictSchemaIdx = new HashMap< CFBamRoleDefPKey, CFBamSchemaRoleBuff >();
			dictBySchemaIdx.put( keySchemaIdx, subdictSchemaIdx );
		}
		subdictSchemaIdx.put( pkey, Buff );

		Map< CFBamRoleDefPKey, CFBamSchemaRoleBuff > subdictRoleScopeIdx;
		if( dictByRoleScopeIdx.containsKey( keyRoleScopeIdx ) ) {
			subdictRoleScopeIdx = dictByRoleScopeIdx.get( keyRoleScopeIdx );
		}
		else {
			subdictRoleScopeIdx = new HashMap< CFBamRoleDefPKey, CFBamSchemaRoleBuff >();
			dictByRoleScopeIdx.put( keyRoleScopeIdx, subdictRoleScopeIdx );
		}
		subdictRoleScopeIdx.put( pkey, Buff );

		Map< CFBamRoleDefPKey, CFBamSchemaRoleBuff > subdictSchRoleScpIdx;
		if( dictBySchRoleScpIdx.containsKey( keySchRoleScpIdx ) ) {
			subdictSchRoleScpIdx = dictBySchRoleScpIdx.get( keySchRoleScpIdx );
		}
		else {
			subdictSchRoleScpIdx = new HashMap< CFBamRoleDefPKey, CFBamSchemaRoleBuff >();
			dictBySchRoleScpIdx.put( keySchRoleScpIdx, subdictSchRoleScpIdx );
		}
		subdictSchRoleScpIdx.put( pkey, Buff );

	}

	public CFBamSchemaRoleBuff readDerived( CFSecAuthorization Authorization,
		CFBamRoleDefPKey PKey )
	{
		final String S_ProcName = "CFBamRamSchemaRole.readDerived";
		CFBamRoleDefPKey key = schema.getFactoryRoleDef().newPKey();
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredId( PKey.getRequiredId() );
		CFBamSchemaRoleBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFBamSchemaRoleBuff lockDerived( CFSecAuthorization Authorization,
		CFBamRoleDefPKey PKey )
	{
		final String S_ProcName = "CFBamRamSchemaRole.readDerived";
		CFBamRoleDefPKey key = schema.getFactoryRoleDef().newPKey();
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredId( PKey.getRequiredId() );
		CFBamSchemaRoleBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFBamSchemaRoleBuff[] readAllDerived( CFSecAuthorization Authorization ) {
		final String S_ProcName = "CFBamRamSchemaRole.readAllDerived";
		CFBamSchemaRoleBuff[] retList = new CFBamSchemaRoleBuff[ dictByPKey.values().size() ];
		Iterator< CFBamSchemaRoleBuff > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	public CFBamSchemaRoleBuff readDerivedByUNameIdx( CFSecAuthorization Authorization,
		long TenantId,
		long ScopeId,
		String Name )
	{
		final String S_ProcName = "CFBamRamRoleDef.readDerivedByUNameIdx";
		CFBamRoleDefBuff buff = schema.getTableRoleDef().readDerivedByUNameIdx( Authorization,
			TenantId,
			ScopeId,
			Name );
		if( buff == null ) {
			return( null );
		}
		else if( buff instanceof CFBamSchemaRoleBuff ) {
			return( (CFBamSchemaRoleBuff)buff );
		}
		else {
			return( null );
		}
	}

	public CFBamSchemaRoleBuff readDerivedByUDefIdx( CFSecAuthorization Authorization,
		long TenantId,
		long ScopeId,
		Long DefSchemaTenantId,
		Long DefSchemaId,
		String Name )
	{
		final String S_ProcName = "CFBamRamRoleDef.readDerivedByUDefIdx";
		CFBamRoleDefBuff buff = schema.getTableRoleDef().readDerivedByUDefIdx( Authorization,
			TenantId,
			ScopeId,
			DefSchemaTenantId,
			DefSchemaId,
			Name );
		if( buff == null ) {
			return( null );
		}
		else if( buff instanceof CFBamSchemaRoleBuff ) {
			return( (CFBamSchemaRoleBuff)buff );
		}
		else {
			return( null );
		}
	}

	public CFBamSchemaRoleBuff[] readDerivedByRoleDefTentIdx( CFSecAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "CFBamRamRoleDef.readDerivedByRoleDefTentIdx";
		CFBamRoleDefBuff buffList[] = schema.getTableRoleDef().readDerivedByRoleDefTentIdx( Authorization,
			TenantId );
		if( buffList == null ) {
			return( null );
		}
		else {
			CFBamRoleDefBuff buff;
			ArrayList<CFBamSchemaRoleBuff> filteredList = new ArrayList<CFBamSchemaRoleBuff>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof CFBamSchemaRoleBuff ) ) {
					filteredList.add( (CFBamSchemaRoleBuff)buff );
				}
			}
			return( filteredList.toArray( new CFBamSchemaRoleBuff[0] ) );
		}
	}

	public CFBamSchemaRoleBuff[] readDerivedByScopeIdx( CFSecAuthorization Authorization,
		long TenantId,
		long ScopeId )
	{
		final String S_ProcName = "CFBamRamRoleDef.readDerivedByScopeIdx";
		CFBamRoleDefBuff buffList[] = schema.getTableRoleDef().readDerivedByScopeIdx( Authorization,
			TenantId,
			ScopeId );
		if( buffList == null ) {
			return( null );
		}
		else {
			CFBamRoleDefBuff buff;
			ArrayList<CFBamSchemaRoleBuff> filteredList = new ArrayList<CFBamSchemaRoleBuff>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof CFBamSchemaRoleBuff ) ) {
					filteredList.add( (CFBamSchemaRoleBuff)buff );
				}
			}
			return( filteredList.toArray( new CFBamSchemaRoleBuff[0] ) );
		}
	}

	public CFBamSchemaRoleBuff[] readDerivedByDefSchemaIdx( CFSecAuthorization Authorization,
		Long DefSchemaTenantId,
		Long DefSchemaId )
	{
		final String S_ProcName = "CFBamRamRoleDef.readDerivedByDefSchemaIdx";
		CFBamRoleDefBuff buffList[] = schema.getTableRoleDef().readDerivedByDefSchemaIdx( Authorization,
			DefSchemaTenantId,
			DefSchemaId );
		if( buffList == null ) {
			return( null );
		}
		else {
			CFBamRoleDefBuff buff;
			ArrayList<CFBamSchemaRoleBuff> filteredList = new ArrayList<CFBamSchemaRoleBuff>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof CFBamSchemaRoleBuff ) ) {
					filteredList.add( (CFBamSchemaRoleBuff)buff );
				}
			}
			return( filteredList.toArray( new CFBamSchemaRoleBuff[0] ) );
		}
	}

	public CFBamSchemaRoleBuff[] readDerivedBySchemaIdx( CFSecAuthorization Authorization,
		long TenantId,
		long SchemaDefId )
	{
		final String S_ProcName = "CFBamRamSchemaRole.readDerivedBySchemaIdx";
		CFBamSchemaRoleBySchemaIdxKey key = schema.getFactorySchemaRole().newSchemaIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredSchemaDefId( SchemaDefId );

		CFBamSchemaRoleBuff[] recArray;
		if( dictBySchemaIdx.containsKey( key ) ) {
			Map< CFBamRoleDefPKey, CFBamSchemaRoleBuff > subdictSchemaIdx
				= dictBySchemaIdx.get( key );
			recArray = new CFBamSchemaRoleBuff[ subdictSchemaIdx.size() ];
			Iterator< CFBamSchemaRoleBuff > iter = subdictSchemaIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< CFBamRoleDefPKey, CFBamSchemaRoleBuff > subdictSchemaIdx
				= new HashMap< CFBamRoleDefPKey, CFBamSchemaRoleBuff >();
			dictBySchemaIdx.put( key, subdictSchemaIdx );
			recArray = new CFBamSchemaRoleBuff[0];
		}
		return( recArray );
	}

	public CFBamSchemaRoleBuff[] readDerivedByRoleScopeIdx( CFSecAuthorization Authorization,
		ICFBamSchema.RoleScopeEnum RoleScope )
	{
		final String S_ProcName = "CFBamRamSchemaRole.readDerivedByRoleScopeIdx";
		CFBamSchemaRoleByRoleScopeIdxKey key = schema.getFactorySchemaRole().newRoleScopeIdxKey();
		key.setRequiredRoleScope( RoleScope );

		CFBamSchemaRoleBuff[] recArray;
		if( dictByRoleScopeIdx.containsKey( key ) ) {
			Map< CFBamRoleDefPKey, CFBamSchemaRoleBuff > subdictRoleScopeIdx
				= dictByRoleScopeIdx.get( key );
			recArray = new CFBamSchemaRoleBuff[ subdictRoleScopeIdx.size() ];
			Iterator< CFBamSchemaRoleBuff > iter = subdictRoleScopeIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< CFBamRoleDefPKey, CFBamSchemaRoleBuff > subdictRoleScopeIdx
				= new HashMap< CFBamRoleDefPKey, CFBamSchemaRoleBuff >();
			dictByRoleScopeIdx.put( key, subdictRoleScopeIdx );
			recArray = new CFBamSchemaRoleBuff[0];
		}
		return( recArray );
	}

	public CFBamSchemaRoleBuff[] readDerivedBySchRoleScpIdx( CFSecAuthorization Authorization,
		long TenantId,
		long SchemaDefId,
		ICFBamSchema.RoleScopeEnum RoleScope )
	{
		final String S_ProcName = "CFBamRamSchemaRole.readDerivedBySchRoleScpIdx";
		CFBamSchemaRoleBySchRoleScpIdxKey key = schema.getFactorySchemaRole().newSchRoleScpIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredSchemaDefId( SchemaDefId );
		key.setRequiredRoleScope( RoleScope );

		CFBamSchemaRoleBuff[] recArray;
		if( dictBySchRoleScpIdx.containsKey( key ) ) {
			Map< CFBamRoleDefPKey, CFBamSchemaRoleBuff > subdictSchRoleScpIdx
				= dictBySchRoleScpIdx.get( key );
			recArray = new CFBamSchemaRoleBuff[ subdictSchRoleScpIdx.size() ];
			Iterator< CFBamSchemaRoleBuff > iter = subdictSchRoleScpIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< CFBamRoleDefPKey, CFBamSchemaRoleBuff > subdictSchRoleScpIdx
				= new HashMap< CFBamRoleDefPKey, CFBamSchemaRoleBuff >();
			dictBySchRoleScpIdx.put( key, subdictSchRoleScpIdx );
			recArray = new CFBamSchemaRoleBuff[0];
		}
		return( recArray );
	}

	public CFBamSchemaRoleBuff readDerivedByIdIdx( CFSecAuthorization Authorization,
		long TenantId,
		long Id )
	{
		final String S_ProcName = "CFBamRamRoleDef.readDerivedByIdIdx() ";
		CFBamRoleDefPKey key = schema.getFactoryRoleDef().newPKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredId( Id );

		CFBamSchemaRoleBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFBamSchemaRoleBuff readBuff( CFSecAuthorization Authorization,
		CFBamRoleDefPKey PKey )
	{
		final String S_ProcName = "CFBamRamSchemaRole.readBuff";
		CFBamSchemaRoleBuff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a88e" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFBamSchemaRoleBuff lockBuff( CFSecAuthorization Authorization,
		CFBamRoleDefPKey PKey )
	{
		final String S_ProcName = "lockBuff";
		CFBamSchemaRoleBuff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a88e" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFBamSchemaRoleBuff[] readAllBuff( CFSecAuthorization Authorization )
	{
		final String S_ProcName = "CFBamRamSchemaRole.readAllBuff";
		CFBamSchemaRoleBuff buff;
		ArrayList<CFBamSchemaRoleBuff> filteredList = new ArrayList<CFBamSchemaRoleBuff>();
		CFBamSchemaRoleBuff[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a88e" ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new CFBamSchemaRoleBuff[0] ) );
	}

	public CFBamSchemaRoleBuff readBuffByIdIdx( CFSecAuthorization Authorization,
		long TenantId,
		long Id )
	{
		final String S_ProcName = "CFBamRamRoleDef.readBuffByIdIdx() ";
		CFBamSchemaRoleBuff buff = readDerivedByIdIdx( Authorization,
			TenantId,
			Id );
		if( ( buff != null ) && buff.getClassCode().equals( "a88d" ) ) {
			return( (CFBamSchemaRoleBuff)buff );
		}
		else {
			return( null );
		}
	}

	public CFBamSchemaRoleBuff readBuffByUNameIdx( CFSecAuthorization Authorization,
		long TenantId,
		long ScopeId,
		String Name )
	{
		final String S_ProcName = "CFBamRamRoleDef.readBuffByUNameIdx() ";
		CFBamSchemaRoleBuff buff = readDerivedByUNameIdx( Authorization,
			TenantId,
			ScopeId,
			Name );
		if( ( buff != null ) && buff.getClassCode().equals( "a88d" ) ) {
			return( (CFBamSchemaRoleBuff)buff );
		}
		else {
			return( null );
		}
	}

	public CFBamSchemaRoleBuff readBuffByUDefIdx( CFSecAuthorization Authorization,
		long TenantId,
		long ScopeId,
		Long DefSchemaTenantId,
		Long DefSchemaId,
		String Name )
	{
		final String S_ProcName = "CFBamRamRoleDef.readBuffByUDefIdx() ";
		CFBamSchemaRoleBuff buff = readDerivedByUDefIdx( Authorization,
			TenantId,
			ScopeId,
			DefSchemaTenantId,
			DefSchemaId,
			Name );
		if( ( buff != null ) && buff.getClassCode().equals( "a88d" ) ) {
			return( (CFBamSchemaRoleBuff)buff );
		}
		else {
			return( null );
		}
	}

	public CFBamSchemaRoleBuff[] readBuffByRoleDefTentIdx( CFSecAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "CFBamRamRoleDef.readBuffByRoleDefTentIdx() ";
		CFBamSchemaRoleBuff buff;
		ArrayList<CFBamSchemaRoleBuff> filteredList = new ArrayList<CFBamSchemaRoleBuff>();
		CFBamSchemaRoleBuff[] buffList = readDerivedByRoleDefTentIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a88d" ) ) {
				filteredList.add( (CFBamSchemaRoleBuff)buff );
			}
		}
		return( filteredList.toArray( new CFBamSchemaRoleBuff[0] ) );
	}

	public CFBamSchemaRoleBuff[] readBuffByScopeIdx( CFSecAuthorization Authorization,
		long TenantId,
		long ScopeId )
	{
		final String S_ProcName = "CFBamRamRoleDef.readBuffByScopeIdx() ";
		CFBamSchemaRoleBuff buff;
		ArrayList<CFBamSchemaRoleBuff> filteredList = new ArrayList<CFBamSchemaRoleBuff>();
		CFBamSchemaRoleBuff[] buffList = readDerivedByScopeIdx( Authorization,
			TenantId,
			ScopeId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a88d" ) ) {
				filteredList.add( (CFBamSchemaRoleBuff)buff );
			}
		}
		return( filteredList.toArray( new CFBamSchemaRoleBuff[0] ) );
	}

	public CFBamSchemaRoleBuff[] readBuffByDefSchemaIdx( CFSecAuthorization Authorization,
		Long DefSchemaTenantId,
		Long DefSchemaId )
	{
		final String S_ProcName = "CFBamRamRoleDef.readBuffByDefSchemaIdx() ";
		CFBamSchemaRoleBuff buff;
		ArrayList<CFBamSchemaRoleBuff> filteredList = new ArrayList<CFBamSchemaRoleBuff>();
		CFBamSchemaRoleBuff[] buffList = readDerivedByDefSchemaIdx( Authorization,
			DefSchemaTenantId,
			DefSchemaId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a88d" ) ) {
				filteredList.add( (CFBamSchemaRoleBuff)buff );
			}
		}
		return( filteredList.toArray( new CFBamSchemaRoleBuff[0] ) );
	}

	public CFBamSchemaRoleBuff[] readBuffBySchemaIdx( CFSecAuthorization Authorization,
		long TenantId,
		long SchemaDefId )
	{
		final String S_ProcName = "CFBamRamSchemaRole.readBuffBySchemaIdx() ";
		CFBamSchemaRoleBuff buff;
		ArrayList<CFBamSchemaRoleBuff> filteredList = new ArrayList<CFBamSchemaRoleBuff>();
		CFBamSchemaRoleBuff[] buffList = readDerivedBySchemaIdx( Authorization,
			TenantId,
			SchemaDefId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a88e" ) ) {
				filteredList.add( (CFBamSchemaRoleBuff)buff );
			}
		}
		return( filteredList.toArray( new CFBamSchemaRoleBuff[0] ) );
	}

	public CFBamSchemaRoleBuff[] readBuffByRoleScopeIdx( CFSecAuthorization Authorization,
		ICFBamSchema.RoleScopeEnum RoleScope )
	{
		final String S_ProcName = "CFBamRamSchemaRole.readBuffByRoleScopeIdx() ";
		CFBamSchemaRoleBuff buff;
		ArrayList<CFBamSchemaRoleBuff> filteredList = new ArrayList<CFBamSchemaRoleBuff>();
		CFBamSchemaRoleBuff[] buffList = readDerivedByRoleScopeIdx( Authorization,
			RoleScope );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a88e" ) ) {
				filteredList.add( (CFBamSchemaRoleBuff)buff );
			}
		}
		return( filteredList.toArray( new CFBamSchemaRoleBuff[0] ) );
	}

	public CFBamSchemaRoleBuff[] readBuffBySchRoleScpIdx( CFSecAuthorization Authorization,
		long TenantId,
		long SchemaDefId,
		ICFBamSchema.RoleScopeEnum RoleScope )
	{
		final String S_ProcName = "CFBamRamSchemaRole.readBuffBySchRoleScpIdx() ";
		CFBamSchemaRoleBuff buff;
		ArrayList<CFBamSchemaRoleBuff> filteredList = new ArrayList<CFBamSchemaRoleBuff>();
		CFBamSchemaRoleBuff[] buffList = readDerivedBySchRoleScpIdx( Authorization,
			TenantId,
			SchemaDefId,
			RoleScope );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a88e" ) ) {
				filteredList.add( (CFBamSchemaRoleBuff)buff );
			}
		}
		return( filteredList.toArray( new CFBamSchemaRoleBuff[0] ) );
	}

	/**
	 *	Read a page array of the specific SchemaRole buffer instances identified by the duplicate key SchemaIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argTenantId	The SchemaRole key attribute of the instance generating the id.
	 *
	 *	@param	argSchemaDefId	The SchemaRole key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	public CFBamSchemaRoleBuff[] pageBuffBySchemaIdx( CFSecAuthorization Authorization,
		long TenantId,
		long SchemaDefId,
		Long priorTenantId,
		Long priorId )
	{
		final String S_ProcName = "pageBuffBySchemaIdx";
		throw new CFLibNotImplementedYetException( getClass(), S_ProcName );
	}

	/**
	 *	Read a page array of the specific SchemaRole buffer instances identified by the duplicate key RoleScopeIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argRoleScope	The SchemaRole key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	public CFBamSchemaRoleBuff[] pageBuffByRoleScopeIdx( CFSecAuthorization Authorization,
		ICFBamSchema.RoleScopeEnum RoleScope,
		Long priorTenantId,
		Long priorId )
	{
		final String S_ProcName = "pageBuffByRoleScopeIdx";
		throw new CFLibNotImplementedYetException( getClass(), S_ProcName );
	}

	/**
	 *	Read a page array of the specific SchemaRole buffer instances identified by the duplicate key SchRoleScpIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argTenantId	The SchemaRole key attribute of the instance generating the id.
	 *
	 *	@param	argSchemaDefId	The SchemaRole key attribute of the instance generating the id.
	 *
	 *	@param	argRoleScope	The SchemaRole key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	public CFBamSchemaRoleBuff[] pageBuffBySchRoleScpIdx( CFSecAuthorization Authorization,
		long TenantId,
		long SchemaDefId,
		ICFBamSchema.RoleScopeEnum RoleScope,
		Long priorTenantId,
		Long priorId )
	{
		final String S_ProcName = "pageBuffBySchRoleScpIdx";
		throw new CFLibNotImplementedYetException( getClass(), S_ProcName );
	}

	public void updateSchemaRole( CFSecAuthorization Authorization,
		CFBamSchemaRoleBuff Buff )
	{
		schema.getTableRoleDef().updateRoleDef( Authorization,
			Buff );
		CFBamRoleDefPKey pkey = schema.getFactoryRoleDef().newPKey();
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredId( Buff.getRequiredId() );
		CFBamSchemaRoleBuff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFLibStaleCacheDetectedException( getClass(),
				"updateSchemaRole",
				"Existing record not found",
				"SchemaRole",
				pkey );
		}
		CFBamSchemaRoleBySchemaIdxKey existingKeySchemaIdx = schema.getFactorySchemaRole().newSchemaIdxKey();
		existingKeySchemaIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeySchemaIdx.setRequiredSchemaDefId( existing.getRequiredSchemaDefId() );

		CFBamSchemaRoleBySchemaIdxKey newKeySchemaIdx = schema.getFactorySchemaRole().newSchemaIdxKey();
		newKeySchemaIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeySchemaIdx.setRequiredSchemaDefId( Buff.getRequiredSchemaDefId() );

		CFBamSchemaRoleByRoleScopeIdxKey existingKeyRoleScopeIdx = schema.getFactorySchemaRole().newRoleScopeIdxKey();
		existingKeyRoleScopeIdx.setRequiredRoleScope( existing.getRequiredRoleScope() );

		CFBamSchemaRoleByRoleScopeIdxKey newKeyRoleScopeIdx = schema.getFactorySchemaRole().newRoleScopeIdxKey();
		newKeyRoleScopeIdx.setRequiredRoleScope( Buff.getRequiredRoleScope() );

		CFBamSchemaRoleBySchRoleScpIdxKey existingKeySchRoleScpIdx = schema.getFactorySchemaRole().newSchRoleScpIdxKey();
		existingKeySchRoleScpIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeySchRoleScpIdx.setRequiredSchemaDefId( existing.getRequiredSchemaDefId() );
		existingKeySchRoleScpIdx.setRequiredRoleScope( existing.getRequiredRoleScope() );

		CFBamSchemaRoleBySchRoleScpIdxKey newKeySchRoleScpIdx = schema.getFactorySchemaRole().newSchRoleScpIdxKey();
		newKeySchRoleScpIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeySchRoleScpIdx.setRequiredSchemaDefId( Buff.getRequiredSchemaDefId() );
		newKeySchRoleScpIdx.setRequiredRoleScope( Buff.getRequiredRoleScope() );

		// Check unique indexes

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableRoleDef().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						"updateSchemaRole",
						"Superclass",
						"SuperClass",
						"RoleDef",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableSchemaDef().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredSchemaDefId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						"updateSchemaRole",
						"Container",
						"Schema",
						"SchemaDef",
						null );
				}
			}
		}

		// Update is valid

		Map< CFBamRoleDefPKey, CFBamSchemaRoleBuff > subdict;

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
			subdict = new HashMap< CFBamRoleDefPKey, CFBamSchemaRoleBuff >();
			dictBySchemaIdx.put( newKeySchemaIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByRoleScopeIdx.get( existingKeyRoleScopeIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByRoleScopeIdx.containsKey( newKeyRoleScopeIdx ) ) {
			subdict = dictByRoleScopeIdx.get( newKeyRoleScopeIdx );
		}
		else {
			subdict = new HashMap< CFBamRoleDefPKey, CFBamSchemaRoleBuff >();
			dictByRoleScopeIdx.put( newKeyRoleScopeIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictBySchRoleScpIdx.get( existingKeySchRoleScpIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictBySchRoleScpIdx.containsKey( newKeySchRoleScpIdx ) ) {
			subdict = dictBySchRoleScpIdx.get( newKeySchRoleScpIdx );
		}
		else {
			subdict = new HashMap< CFBamRoleDefPKey, CFBamSchemaRoleBuff >();
			dictBySchRoleScpIdx.put( newKeySchRoleScpIdx, subdict );
		}
		subdict.put( pkey, Buff );

	}

	public void deleteSchemaRole( CFSecAuthorization Authorization,
		CFBamSchemaRoleBuff Buff )
	{
		final String S_ProcName = "CFBamRamSchemaRoleTable.deleteSchemaRole() ";
		String classCode;
		CFBamRoleDefPKey pkey = schema.getFactoryRoleDef().newPKey();
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredId( Buff.getRequiredId() );
		CFBamSchemaRoleBuff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFLibCollisionDetectedException( getClass(),
				"deleteSchemaRole",
				pkey );
		}
		CFBamSchemaRoleBySchemaIdxKey keySchemaIdx = schema.getFactorySchemaRole().newSchemaIdxKey();
		keySchemaIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keySchemaIdx.setRequiredSchemaDefId( existing.getRequiredSchemaDefId() );

		CFBamSchemaRoleByRoleScopeIdxKey keyRoleScopeIdx = schema.getFactorySchemaRole().newRoleScopeIdxKey();
		keyRoleScopeIdx.setRequiredRoleScope( existing.getRequiredRoleScope() );

		CFBamSchemaRoleBySchRoleScpIdxKey keySchRoleScpIdx = schema.getFactorySchemaRole().newSchRoleScpIdxKey();
		keySchRoleScpIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keySchRoleScpIdx.setRequiredSchemaDefId( existing.getRequiredSchemaDefId() );
		keySchRoleScpIdx.setRequiredRoleScope( existing.getRequiredRoleScope() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< CFBamRoleDefPKey, CFBamSchemaRoleBuff > subdict;

		dictByPKey.remove( pkey );

		subdict = dictBySchemaIdx.get( keySchemaIdx );
		subdict.remove( pkey );

		subdict = dictByRoleScopeIdx.get( keyRoleScopeIdx );
		subdict.remove( pkey );

		subdict = dictBySchRoleScpIdx.get( keySchRoleScpIdx );
		subdict.remove( pkey );

		schema.getTableRoleDef().deleteRoleDef( Authorization,
			Buff );
	}
	public void deleteSchemaRoleBySchemaIdx( CFSecAuthorization Authorization,
		long argTenantId,
		long argSchemaDefId )
	{
		CFBamSchemaRoleBySchemaIdxKey key = schema.getFactorySchemaRole().newSchemaIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredSchemaDefId( argSchemaDefId );
		deleteSchemaRoleBySchemaIdx( Authorization, key );
	}

	public void deleteSchemaRoleBySchemaIdx( CFSecAuthorization Authorization,
		CFBamSchemaRoleBySchemaIdxKey argKey )
	{
		CFBamSchemaRoleBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFBamSchemaRoleBuff> matchSet = new LinkedList<CFBamSchemaRoleBuff>();
		Iterator<CFBamSchemaRoleBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamSchemaRoleBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableSchemaRole().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteSchemaRole( Authorization, cur );
		}
	}

	public void deleteSchemaRoleByRoleScopeIdx( CFSecAuthorization Authorization,
		ICFBamSchema.RoleScopeEnum argRoleScope )
	{
		CFBamSchemaRoleByRoleScopeIdxKey key = schema.getFactorySchemaRole().newRoleScopeIdxKey();
		key.setRequiredRoleScope( argRoleScope );
		deleteSchemaRoleByRoleScopeIdx( Authorization, key );
	}

	public void deleteSchemaRoleByRoleScopeIdx( CFSecAuthorization Authorization,
		CFBamSchemaRoleByRoleScopeIdxKey argKey )
	{
		CFBamSchemaRoleBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFBamSchemaRoleBuff> matchSet = new LinkedList<CFBamSchemaRoleBuff>();
		Iterator<CFBamSchemaRoleBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamSchemaRoleBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableSchemaRole().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteSchemaRole( Authorization, cur );
		}
	}

	public void deleteSchemaRoleBySchRoleScpIdx( CFSecAuthorization Authorization,
		long argTenantId,
		long argSchemaDefId,
		ICFBamSchema.RoleScopeEnum argRoleScope )
	{
		CFBamSchemaRoleBySchRoleScpIdxKey key = schema.getFactorySchemaRole().newSchRoleScpIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredSchemaDefId( argSchemaDefId );
		key.setRequiredRoleScope( argRoleScope );
		deleteSchemaRoleBySchRoleScpIdx( Authorization, key );
	}

	public void deleteSchemaRoleBySchRoleScpIdx( CFSecAuthorization Authorization,
		CFBamSchemaRoleBySchRoleScpIdxKey argKey )
	{
		CFBamSchemaRoleBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFBamSchemaRoleBuff> matchSet = new LinkedList<CFBamSchemaRoleBuff>();
		Iterator<CFBamSchemaRoleBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamSchemaRoleBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableSchemaRole().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteSchemaRole( Authorization, cur );
		}
	}

	public void deleteSchemaRoleByIdIdx( CFSecAuthorization Authorization,
		long argTenantId,
		long argId )
	{
		CFBamRoleDefPKey key = schema.getFactoryRoleDef().newPKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredId( argId );
		deleteSchemaRoleByIdIdx( Authorization, key );
	}

	public void deleteSchemaRoleByIdIdx( CFSecAuthorization Authorization,
		CFBamRoleDefPKey argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		CFBamSchemaRoleBuff cur;
		LinkedList<CFBamSchemaRoleBuff> matchSet = new LinkedList<CFBamSchemaRoleBuff>();
		Iterator<CFBamSchemaRoleBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamSchemaRoleBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableSchemaRole().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteSchemaRole( Authorization, cur );
		}
	}

	public void deleteSchemaRoleByUNameIdx( CFSecAuthorization Authorization,
		long argTenantId,
		long argScopeId,
		String argName )
	{
		CFBamRoleDefByUNameIdxKey key = schema.getFactoryRoleDef().newUNameIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredScopeId( argScopeId );
		key.setRequiredName( argName );
		deleteSchemaRoleByUNameIdx( Authorization, key );
	}

	public void deleteSchemaRoleByUNameIdx( CFSecAuthorization Authorization,
		CFBamRoleDefByUNameIdxKey argKey )
	{
		CFBamSchemaRoleBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFBamSchemaRoleBuff> matchSet = new LinkedList<CFBamSchemaRoleBuff>();
		Iterator<CFBamSchemaRoleBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamSchemaRoleBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableSchemaRole().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteSchemaRole( Authorization, cur );
		}
	}

	public void deleteSchemaRoleByUDefIdx( CFSecAuthorization Authorization,
		long argTenantId,
		long argScopeId,
		Long argDefSchemaTenantId,
		Long argDefSchemaId,
		String argName )
	{
		CFBamRoleDefByUDefIdxKey key = schema.getFactoryRoleDef().newUDefIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredScopeId( argScopeId );
		key.setOptionalDefSchemaTenantId( argDefSchemaTenantId );
		key.setOptionalDefSchemaId( argDefSchemaId );
		key.setRequiredName( argName );
		deleteSchemaRoleByUDefIdx( Authorization, key );
	}

	public void deleteSchemaRoleByUDefIdx( CFSecAuthorization Authorization,
		CFBamRoleDefByUDefIdxKey argKey )
	{
		CFBamSchemaRoleBuff cur;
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
		LinkedList<CFBamSchemaRoleBuff> matchSet = new LinkedList<CFBamSchemaRoleBuff>();
		Iterator<CFBamSchemaRoleBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamSchemaRoleBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableSchemaRole().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteSchemaRole( Authorization, cur );
		}
	}

	public void deleteSchemaRoleByRoleDefTentIdx( CFSecAuthorization Authorization,
		long argTenantId )
	{
		CFBamRoleDefByRoleDefTentIdxKey key = schema.getFactoryRoleDef().newRoleDefTentIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteSchemaRoleByRoleDefTentIdx( Authorization, key );
	}

	public void deleteSchemaRoleByRoleDefTentIdx( CFSecAuthorization Authorization,
		CFBamRoleDefByRoleDefTentIdxKey argKey )
	{
		CFBamSchemaRoleBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFBamSchemaRoleBuff> matchSet = new LinkedList<CFBamSchemaRoleBuff>();
		Iterator<CFBamSchemaRoleBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamSchemaRoleBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableSchemaRole().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteSchemaRole( Authorization, cur );
		}
	}

	public void deleteSchemaRoleByScopeIdx( CFSecAuthorization Authorization,
		long argTenantId,
		long argScopeId )
	{
		CFBamRoleDefByScopeIdxKey key = schema.getFactoryRoleDef().newScopeIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredScopeId( argScopeId );
		deleteSchemaRoleByScopeIdx( Authorization, key );
	}

	public void deleteSchemaRoleByScopeIdx( CFSecAuthorization Authorization,
		CFBamRoleDefByScopeIdxKey argKey )
	{
		CFBamSchemaRoleBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFBamSchemaRoleBuff> matchSet = new LinkedList<CFBamSchemaRoleBuff>();
		Iterator<CFBamSchemaRoleBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamSchemaRoleBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableSchemaRole().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteSchemaRole( Authorization, cur );
		}
	}

	public void deleteSchemaRoleByDefSchemaIdx( CFSecAuthorization Authorization,
		Long argDefSchemaTenantId,
		Long argDefSchemaId )
	{
		CFBamRoleDefByDefSchemaIdxKey key = schema.getFactoryRoleDef().newDefSchemaIdxKey();
		key.setOptionalDefSchemaTenantId( argDefSchemaTenantId );
		key.setOptionalDefSchemaId( argDefSchemaId );
		deleteSchemaRoleByDefSchemaIdx( Authorization, key );
	}

	public void deleteSchemaRoleByDefSchemaIdx( CFSecAuthorization Authorization,
		CFBamRoleDefByDefSchemaIdxKey argKey )
	{
		CFBamSchemaRoleBuff cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalDefSchemaTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalDefSchemaId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFBamSchemaRoleBuff> matchSet = new LinkedList<CFBamSchemaRoleBuff>();
		Iterator<CFBamSchemaRoleBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamSchemaRoleBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableSchemaRole().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteSchemaRole( Authorization, cur );
		}
	}

	public void releasePreparedStatements() {
	}
}

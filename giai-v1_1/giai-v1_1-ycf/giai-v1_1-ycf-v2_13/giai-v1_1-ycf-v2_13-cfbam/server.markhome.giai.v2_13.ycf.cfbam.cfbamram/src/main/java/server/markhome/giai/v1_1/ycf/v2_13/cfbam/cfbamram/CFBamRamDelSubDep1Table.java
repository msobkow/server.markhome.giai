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
 *	CFBamRamDelSubDep1Table in-memory RAM DbIO implementation
 *	for DelSubDep1.
 */
public class CFBamRamDelSubDep1Table
	implements ICFBamDelSubDep1Table
{
	private ICFBamSchema schema;
	private Map< CFBamScopePKey,
				CFBamDelSubDep1Buff > dictByPKey
		= new HashMap< CFBamScopePKey,
				CFBamDelSubDep1Buff >();
	private Map< CFBamDelSubDep1ByDelTopDepIdxKey,
				Map< CFBamScopePKey,
					CFBamDelSubDep1Buff >> dictByDelTopDepIdx
		= new HashMap< CFBamDelSubDep1ByDelTopDepIdxKey,
				Map< CFBamScopePKey,
					CFBamDelSubDep1Buff >>();
	private Map< CFBamDelSubDep1ByUNameIdxKey,
			CFBamDelSubDep1Buff > dictByUNameIdx
		= new HashMap< CFBamDelSubDep1ByUNameIdxKey,
			CFBamDelSubDep1Buff >();

	public CFBamRamDelSubDep1Table( ICFBamSchema argSchema ) {
		schema = argSchema;
	}

	public void createDelSubDep1( CFSecAuthorization Authorization,
		CFBamDelSubDep1Buff Buff )
	{
		final String S_ProcName = "createDelSubDep1";
		schema.getTableDelDep().createDelDep( Authorization,
			Buff );
		CFBamScopePKey pkey = schema.getFactoryScope().newPKey();
		pkey.setClassCode( Buff.getClassCode() );
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredId( Buff.getRequiredId() );
		CFBamDelSubDep1ByDelTopDepIdxKey keyDelTopDepIdx = schema.getFactoryDelSubDep1().newDelTopDepIdxKey();
		keyDelTopDepIdx.setRequiredDelTopDepTenantId( Buff.getRequiredDelTopDepTenantId() );
		keyDelTopDepIdx.setRequiredDelTopDepId( Buff.getRequiredDelTopDepId() );

		CFBamDelSubDep1ByUNameIdxKey keyUNameIdx = schema.getFactoryDelSubDep1().newUNameIdxKey();
		keyUNameIdx.setRequiredDelTopDepTenantId( Buff.getRequiredDelTopDepTenantId() );
		keyUNameIdx.setRequiredDelTopDepId( Buff.getRequiredDelTopDepId() );
		keyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFLibPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUNameIdx.containsKey( keyUNameIdx ) ) {
			throw new CFLibUniqueIndexViolationException( getClass(),
				S_ProcName,
				"DelSubDep1UNameIdx",
				keyUNameIdx );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableDelDep().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						S_ProcName,
						"Superclass",
						"SuperClass",
						"DelDep",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableDelTopDep().readDerivedByIdIdx( Authorization,
						Buff.getRequiredDelTopDepTenantId(),
						Buff.getRequiredDelTopDepId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"DelTopDep",
						"DelTopDep",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< CFBamScopePKey, CFBamDelSubDep1Buff > subdictDelTopDepIdx;
		if( dictByDelTopDepIdx.containsKey( keyDelTopDepIdx ) ) {
			subdictDelTopDepIdx = dictByDelTopDepIdx.get( keyDelTopDepIdx );
		}
		else {
			subdictDelTopDepIdx = new HashMap< CFBamScopePKey, CFBamDelSubDep1Buff >();
			dictByDelTopDepIdx.put( keyDelTopDepIdx, subdictDelTopDepIdx );
		}
		subdictDelTopDepIdx.put( pkey, Buff );

		dictByUNameIdx.put( keyUNameIdx, Buff );

	}

	public CFBamDelSubDep1Buff readDerived( CFSecAuthorization Authorization,
		CFBamScopePKey PKey )
	{
		final String S_ProcName = "CFBamRamDelSubDep1.readDerived";
		CFBamScopePKey key = schema.getFactoryScope().newPKey();
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredId( PKey.getRequiredId() );
		CFBamDelSubDep1Buff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFBamDelSubDep1Buff lockDerived( CFSecAuthorization Authorization,
		CFBamScopePKey PKey )
	{
		final String S_ProcName = "CFBamRamDelSubDep1.readDerived";
		CFBamScopePKey key = schema.getFactoryScope().newPKey();
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredId( PKey.getRequiredId() );
		CFBamDelSubDep1Buff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFBamDelSubDep1Buff[] readAllDerived( CFSecAuthorization Authorization ) {
		final String S_ProcName = "CFBamRamDelSubDep1.readAllDerived";
		CFBamDelSubDep1Buff[] retList = new CFBamDelSubDep1Buff[ dictByPKey.values().size() ];
		Iterator< CFBamDelSubDep1Buff > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	public CFBamDelSubDep1Buff[] readDerivedByTenantIdx( CFSecAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "CFBamRamScope.readDerivedByTenantIdx";
		CFBamScopeBuff buffList[] = schema.getTableScope().readDerivedByTenantIdx( Authorization,
			TenantId );
		if( buffList == null ) {
			return( null );
		}
		else {
			CFBamScopeBuff buff;
			ArrayList<CFBamDelSubDep1Buff> filteredList = new ArrayList<CFBamDelSubDep1Buff>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof CFBamDelSubDep1Buff ) ) {
					filteredList.add( (CFBamDelSubDep1Buff)buff );
				}
			}
			return( filteredList.toArray( new CFBamDelSubDep1Buff[0] ) );
		}
	}

	public CFBamDelSubDep1Buff[] readDerivedByDefSchemaIdx( CFSecAuthorization Authorization,
		Long DefSchemaTenantId,
		Long DefSchemaId )
	{
		final String S_ProcName = "CFBamRamDelDep.readDerivedByDefSchemaIdx";
		CFBamDelDepBuff buffList[] = schema.getTableDelDep().readDerivedByDefSchemaIdx( Authorization,
			DefSchemaTenantId,
			DefSchemaId );
		if( buffList == null ) {
			return( null );
		}
		else {
			CFBamDelDepBuff buff;
			ArrayList<CFBamDelSubDep1Buff> filteredList = new ArrayList<CFBamDelSubDep1Buff>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof CFBamDelSubDep1Buff ) ) {
					filteredList.add( (CFBamDelSubDep1Buff)buff );
				}
			}
			return( filteredList.toArray( new CFBamDelSubDep1Buff[0] ) );
		}
	}

	public CFBamDelSubDep1Buff[] readDerivedByDelDepIdx( CFSecAuthorization Authorization,
		long RelationTenantId,
		long RelationId )
	{
		final String S_ProcName = "CFBamRamDelDep.readDerivedByDelDepIdx";
		CFBamDelDepBuff buffList[] = schema.getTableDelDep().readDerivedByDelDepIdx( Authorization,
			RelationTenantId,
			RelationId );
		if( buffList == null ) {
			return( null );
		}
		else {
			CFBamDelDepBuff buff;
			ArrayList<CFBamDelSubDep1Buff> filteredList = new ArrayList<CFBamDelSubDep1Buff>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof CFBamDelSubDep1Buff ) ) {
					filteredList.add( (CFBamDelSubDep1Buff)buff );
				}
			}
			return( filteredList.toArray( new CFBamDelSubDep1Buff[0] ) );
		}
	}

	public CFBamDelSubDep1Buff[] readDerivedByDelTopDepIdx( CFSecAuthorization Authorization,
		long DelTopDepTenantId,
		long DelTopDepId )
	{
		final String S_ProcName = "CFBamRamDelSubDep1.readDerivedByDelTopDepIdx";
		CFBamDelSubDep1ByDelTopDepIdxKey key = schema.getFactoryDelSubDep1().newDelTopDepIdxKey();
		key.setRequiredDelTopDepTenantId( DelTopDepTenantId );
		key.setRequiredDelTopDepId( DelTopDepId );

		CFBamDelSubDep1Buff[] recArray;
		if( dictByDelTopDepIdx.containsKey( key ) ) {
			Map< CFBamScopePKey, CFBamDelSubDep1Buff > subdictDelTopDepIdx
				= dictByDelTopDepIdx.get( key );
			recArray = new CFBamDelSubDep1Buff[ subdictDelTopDepIdx.size() ];
			Iterator< CFBamDelSubDep1Buff > iter = subdictDelTopDepIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< CFBamScopePKey, CFBamDelSubDep1Buff > subdictDelTopDepIdx
				= new HashMap< CFBamScopePKey, CFBamDelSubDep1Buff >();
			dictByDelTopDepIdx.put( key, subdictDelTopDepIdx );
			recArray = new CFBamDelSubDep1Buff[0];
		}
		return( recArray );
	}

	public CFBamDelSubDep1Buff readDerivedByUNameIdx( CFSecAuthorization Authorization,
		long DelTopDepTenantId,
		long DelTopDepId,
		String Name )
	{
		final String S_ProcName = "CFBamRamDelSubDep1.readDerivedByUNameIdx";
		CFBamDelSubDep1ByUNameIdxKey key = schema.getFactoryDelSubDep1().newUNameIdxKey();
		key.setRequiredDelTopDepTenantId( DelTopDepTenantId );
		key.setRequiredDelTopDepId( DelTopDepId );
		key.setRequiredName( Name );

		CFBamDelSubDep1Buff buff;
		if( dictByUNameIdx.containsKey( key ) ) {
			buff = dictByUNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFBamDelSubDep1Buff readDerivedByIdIdx( CFSecAuthorization Authorization,
		long TenantId,
		long Id )
	{
		final String S_ProcName = "CFBamRamScope.readDerivedByIdIdx() ";
		CFBamScopePKey key = schema.getFactoryScope().newPKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredId( Id );

		CFBamDelSubDep1Buff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFBamDelSubDep1Buff readBuff( CFSecAuthorization Authorization,
		CFBamScopePKey PKey )
	{
		final String S_ProcName = "CFBamRamDelSubDep1.readBuff";
		CFBamDelSubDep1Buff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a81b" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFBamDelSubDep1Buff lockBuff( CFSecAuthorization Authorization,
		CFBamScopePKey PKey )
	{
		final String S_ProcName = "lockBuff";
		CFBamDelSubDep1Buff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a81b" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFBamDelSubDep1Buff[] readAllBuff( CFSecAuthorization Authorization )
	{
		final String S_ProcName = "CFBamRamDelSubDep1.readAllBuff";
		CFBamDelSubDep1Buff buff;
		ArrayList<CFBamDelSubDep1Buff> filteredList = new ArrayList<CFBamDelSubDep1Buff>();
		CFBamDelSubDep1Buff[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a81b" ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new CFBamDelSubDep1Buff[0] ) );
	}

	public CFBamDelSubDep1Buff readBuffByIdIdx( CFSecAuthorization Authorization,
		long TenantId,
		long Id )
	{
		final String S_ProcName = "CFBamRamScope.readBuffByIdIdx() ";
		CFBamDelSubDep1Buff buff = readDerivedByIdIdx( Authorization,
			TenantId,
			Id );
		if( ( buff != null ) && buff.getClassCode().equals( "a801" ) ) {
			return( (CFBamDelSubDep1Buff)buff );
		}
		else {
			return( null );
		}
	}

	public CFBamDelSubDep1Buff[] readBuffByTenantIdx( CFSecAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "CFBamRamScope.readBuffByTenantIdx() ";
		CFBamDelSubDep1Buff buff;
		ArrayList<CFBamDelSubDep1Buff> filteredList = new ArrayList<CFBamDelSubDep1Buff>();
		CFBamDelSubDep1Buff[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a801" ) ) {
				filteredList.add( (CFBamDelSubDep1Buff)buff );
			}
		}
		return( filteredList.toArray( new CFBamDelSubDep1Buff[0] ) );
	}

	public CFBamDelSubDep1Buff[] readBuffByDefSchemaIdx( CFSecAuthorization Authorization,
		Long DefSchemaTenantId,
		Long DefSchemaId )
	{
		final String S_ProcName = "CFBamRamDelDep.readBuffByDefSchemaIdx() ";
		CFBamDelSubDep1Buff buff;
		ArrayList<CFBamDelSubDep1Buff> filteredList = new ArrayList<CFBamDelSubDep1Buff>();
		CFBamDelSubDep1Buff[] buffList = readDerivedByDefSchemaIdx( Authorization,
			DefSchemaTenantId,
			DefSchemaId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a81a" ) ) {
				filteredList.add( (CFBamDelSubDep1Buff)buff );
			}
		}
		return( filteredList.toArray( new CFBamDelSubDep1Buff[0] ) );
	}

	public CFBamDelSubDep1Buff[] readBuffByDelDepIdx( CFSecAuthorization Authorization,
		long RelationTenantId,
		long RelationId )
	{
		final String S_ProcName = "CFBamRamDelDep.readBuffByDelDepIdx() ";
		CFBamDelSubDep1Buff buff;
		ArrayList<CFBamDelSubDep1Buff> filteredList = new ArrayList<CFBamDelSubDep1Buff>();
		CFBamDelSubDep1Buff[] buffList = readDerivedByDelDepIdx( Authorization,
			RelationTenantId,
			RelationId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a81a" ) ) {
				filteredList.add( (CFBamDelSubDep1Buff)buff );
			}
		}
		return( filteredList.toArray( new CFBamDelSubDep1Buff[0] ) );
	}

	public CFBamDelSubDep1Buff[] readBuffByDelTopDepIdx( CFSecAuthorization Authorization,
		long DelTopDepTenantId,
		long DelTopDepId )
	{
		final String S_ProcName = "CFBamRamDelSubDep1.readBuffByDelTopDepIdx() ";
		CFBamDelSubDep1Buff buff;
		ArrayList<CFBamDelSubDep1Buff> filteredList = new ArrayList<CFBamDelSubDep1Buff>();
		CFBamDelSubDep1Buff[] buffList = readDerivedByDelTopDepIdx( Authorization,
			DelTopDepTenantId,
			DelTopDepId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a81b" ) ) {
				filteredList.add( (CFBamDelSubDep1Buff)buff );
			}
		}
		return( filteredList.toArray( new CFBamDelSubDep1Buff[0] ) );
	}

	public CFBamDelSubDep1Buff readBuffByUNameIdx( CFSecAuthorization Authorization,
		long DelTopDepTenantId,
		long DelTopDepId,
		String Name )
	{
		final String S_ProcName = "CFBamRamDelSubDep1.readBuffByUNameIdx() ";
		CFBamDelSubDep1Buff buff = readDerivedByUNameIdx( Authorization,
			DelTopDepTenantId,
			DelTopDepId,
			Name );
		if( ( buff != null ) && buff.getClassCode().equals( "a81b" ) ) {
			return( (CFBamDelSubDep1Buff)buff );
		}
		else {
			return( null );
		}
	}

	/**
	 *	Read a page array of the specific DelSubDep1 buffer instances identified by the duplicate key DefSchemaIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argDefSchemaTenantId	The DelSubDep1 key attribute of the instance generating the id.
	 *
	 *	@param	argDefSchemaId	The DelSubDep1 key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	public CFBamDelSubDep1Buff[] pageBuffByDefSchemaIdx( CFSecAuthorization Authorization,
		Long DefSchemaTenantId,
		Long DefSchemaId,
		Long priorTenantId,
		Long priorId )
	{
		final String S_ProcName = "pageBuffByDefSchemaIdx";
		throw new CFLibNotImplementedYetException( getClass(), S_ProcName );
	}

	/**
	 *	Read a page array of the specific DelSubDep1 buffer instances identified by the duplicate key DelDepIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argRelationTenantId	The DelSubDep1 key attribute of the instance generating the id.
	 *
	 *	@param	argRelationId	The DelSubDep1 key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	public CFBamDelSubDep1Buff[] pageBuffByDelDepIdx( CFSecAuthorization Authorization,
		long RelationTenantId,
		long RelationId,
		Long priorTenantId,
		Long priorId )
	{
		final String S_ProcName = "pageBuffByDelDepIdx";
		throw new CFLibNotImplementedYetException( getClass(), S_ProcName );
	}

	/**
	 *	Read a page array of the specific DelSubDep1 buffer instances identified by the duplicate key DelTopDepIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argDelTopDepTenantId	The DelSubDep1 key attribute of the instance generating the id.
	 *
	 *	@param	argDelTopDepId	The DelSubDep1 key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	public CFBamDelSubDep1Buff[] pageBuffByDelTopDepIdx( CFSecAuthorization Authorization,
		long DelTopDepTenantId,
		long DelTopDepId,
		Long priorTenantId,
		Long priorId )
	{
		final String S_ProcName = "pageBuffByDelTopDepIdx";
		throw new CFLibNotImplementedYetException( getClass(), S_ProcName );
	}

	public void updateDelSubDep1( CFSecAuthorization Authorization,
		CFBamDelSubDep1Buff Buff )
	{
		schema.getTableDelDep().updateDelDep( Authorization,
			Buff );
		CFBamScopePKey pkey = schema.getFactoryScope().newPKey();
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredId( Buff.getRequiredId() );
		CFBamDelSubDep1Buff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFLibStaleCacheDetectedException( getClass(),
				"updateDelSubDep1",
				"Existing record not found",
				"DelSubDep1",
				pkey );
		}
		CFBamDelSubDep1ByDelTopDepIdxKey existingKeyDelTopDepIdx = schema.getFactoryDelSubDep1().newDelTopDepIdxKey();
		existingKeyDelTopDepIdx.setRequiredDelTopDepTenantId( existing.getRequiredDelTopDepTenantId() );
		existingKeyDelTopDepIdx.setRequiredDelTopDepId( existing.getRequiredDelTopDepId() );

		CFBamDelSubDep1ByDelTopDepIdxKey newKeyDelTopDepIdx = schema.getFactoryDelSubDep1().newDelTopDepIdxKey();
		newKeyDelTopDepIdx.setRequiredDelTopDepTenantId( Buff.getRequiredDelTopDepTenantId() );
		newKeyDelTopDepIdx.setRequiredDelTopDepId( Buff.getRequiredDelTopDepId() );

		CFBamDelSubDep1ByUNameIdxKey existingKeyUNameIdx = schema.getFactoryDelSubDep1().newUNameIdxKey();
		existingKeyUNameIdx.setRequiredDelTopDepTenantId( existing.getRequiredDelTopDepTenantId() );
		existingKeyUNameIdx.setRequiredDelTopDepId( existing.getRequiredDelTopDepId() );
		existingKeyUNameIdx.setRequiredName( existing.getRequiredName() );

		CFBamDelSubDep1ByUNameIdxKey newKeyUNameIdx = schema.getFactoryDelSubDep1().newUNameIdxKey();
		newKeyUNameIdx.setRequiredDelTopDepTenantId( Buff.getRequiredDelTopDepTenantId() );
		newKeyUNameIdx.setRequiredDelTopDepId( Buff.getRequiredDelTopDepId() );
		newKeyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyUNameIdx.equals( newKeyUNameIdx ) ) {
			if( dictByUNameIdx.containsKey( newKeyUNameIdx ) ) {
				throw new CFLibUniqueIndexViolationException( getClass(),
					"updateDelSubDep1",
					"DelSubDep1UNameIdx",
					newKeyUNameIdx );
			}
		}

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableDelDep().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						"updateDelSubDep1",
						"Superclass",
						"SuperClass",
						"DelDep",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableDelTopDep().readDerivedByIdIdx( Authorization,
						Buff.getRequiredDelTopDepTenantId(),
						Buff.getRequiredDelTopDepId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						"updateDelSubDep1",
						"Container",
						"DelTopDep",
						"DelTopDep",
						null );
				}
			}
		}

		// Update is valid

		Map< CFBamScopePKey, CFBamDelSubDep1Buff > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByDelTopDepIdx.get( existingKeyDelTopDepIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByDelTopDepIdx.containsKey( newKeyDelTopDepIdx ) ) {
			subdict = dictByDelTopDepIdx.get( newKeyDelTopDepIdx );
		}
		else {
			subdict = new HashMap< CFBamScopePKey, CFBamDelSubDep1Buff >();
			dictByDelTopDepIdx.put( newKeyDelTopDepIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByUNameIdx.remove( existingKeyUNameIdx );
		dictByUNameIdx.put( newKeyUNameIdx, Buff );

	}

	public void deleteDelSubDep1( CFSecAuthorization Authorization,
		CFBamDelSubDep1Buff Buff )
	{
		final String S_ProcName = "CFBamRamDelSubDep1Table.deleteDelSubDep1() ";
		String classCode;
		CFBamScopePKey pkey = schema.getFactoryScope().newPKey();
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredId( Buff.getRequiredId() );
		CFBamDelSubDep1Buff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFLibCollisionDetectedException( getClass(),
				"deleteDelSubDep1",
				pkey );
		}
		// Short circuit self-referential code to prevent stack overflows
		Object arrCheckDelDep[] = schema.getTableDelSubDep2().readDerivedByContDelDep1Idx( Authorization,
						existing.getRequiredTenantId(),
						existing.getRequiredId() );
		if( arrCheckDelDep.length > 0 ) {
			schema.getTableDelSubDep2().deleteDelSubDep2ByContDelDep1Idx( Authorization,
						existing.getRequiredTenantId(),
						existing.getRequiredId() );
		}
		CFBamDelSubDep1ByDelTopDepIdxKey keyDelTopDepIdx = schema.getFactoryDelSubDep1().newDelTopDepIdxKey();
		keyDelTopDepIdx.setRequiredDelTopDepTenantId( existing.getRequiredDelTopDepTenantId() );
		keyDelTopDepIdx.setRequiredDelTopDepId( existing.getRequiredDelTopDepId() );

		CFBamDelSubDep1ByUNameIdxKey keyUNameIdx = schema.getFactoryDelSubDep1().newUNameIdxKey();
		keyUNameIdx.setRequiredDelTopDepTenantId( existing.getRequiredDelTopDepTenantId() );
		keyUNameIdx.setRequiredDelTopDepId( existing.getRequiredDelTopDepId() );
		keyUNameIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< CFBamScopePKey, CFBamDelSubDep1Buff > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByDelTopDepIdx.get( keyDelTopDepIdx );
		subdict.remove( pkey );

		dictByUNameIdx.remove( keyUNameIdx );

		schema.getTableDelDep().deleteDelDep( Authorization,
			Buff );
	}
	public void deleteDelSubDep1ByDelTopDepIdx( CFSecAuthorization Authorization,
		long argDelTopDepTenantId,
		long argDelTopDepId )
	{
		CFBamDelSubDep1ByDelTopDepIdxKey key = schema.getFactoryDelSubDep1().newDelTopDepIdxKey();
		key.setRequiredDelTopDepTenantId( argDelTopDepTenantId );
		key.setRequiredDelTopDepId( argDelTopDepId );
		deleteDelSubDep1ByDelTopDepIdx( Authorization, key );
	}

	public void deleteDelSubDep1ByDelTopDepIdx( CFSecAuthorization Authorization,
		CFBamDelSubDep1ByDelTopDepIdxKey argKey )
	{
		CFBamDelSubDep1Buff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFBamDelSubDep1Buff> matchSet = new LinkedList<CFBamDelSubDep1Buff>();
		Iterator<CFBamDelSubDep1Buff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamDelSubDep1Buff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableDelSubDep1().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteDelSubDep1( Authorization, cur );
		}
	}

	public void deleteDelSubDep1ByUNameIdx( CFSecAuthorization Authorization,
		long argDelTopDepTenantId,
		long argDelTopDepId,
		String argName )
	{
		CFBamDelSubDep1ByUNameIdxKey key = schema.getFactoryDelSubDep1().newUNameIdxKey();
		key.setRequiredDelTopDepTenantId( argDelTopDepTenantId );
		key.setRequiredDelTopDepId( argDelTopDepId );
		key.setRequiredName( argName );
		deleteDelSubDep1ByUNameIdx( Authorization, key );
	}

	public void deleteDelSubDep1ByUNameIdx( CFSecAuthorization Authorization,
		CFBamDelSubDep1ByUNameIdxKey argKey )
	{
		CFBamDelSubDep1Buff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFBamDelSubDep1Buff> matchSet = new LinkedList<CFBamDelSubDep1Buff>();
		Iterator<CFBamDelSubDep1Buff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamDelSubDep1Buff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableDelSubDep1().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteDelSubDep1( Authorization, cur );
		}
	}

	public void deleteDelSubDep1ByDefSchemaIdx( CFSecAuthorization Authorization,
		Long argDefSchemaTenantId,
		Long argDefSchemaId )
	{
		CFBamDelDepByDefSchemaIdxKey key = schema.getFactoryDelDep().newDefSchemaIdxKey();
		key.setOptionalDefSchemaTenantId( argDefSchemaTenantId );
		key.setOptionalDefSchemaId( argDefSchemaId );
		deleteDelSubDep1ByDefSchemaIdx( Authorization, key );
	}

	public void deleteDelSubDep1ByDefSchemaIdx( CFSecAuthorization Authorization,
		CFBamDelDepByDefSchemaIdxKey argKey )
	{
		CFBamDelSubDep1Buff cur;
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
		LinkedList<CFBamDelSubDep1Buff> matchSet = new LinkedList<CFBamDelSubDep1Buff>();
		Iterator<CFBamDelSubDep1Buff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamDelSubDep1Buff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableDelSubDep1().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteDelSubDep1( Authorization, cur );
		}
	}

	public void deleteDelSubDep1ByDelDepIdx( CFSecAuthorization Authorization,
		long argRelationTenantId,
		long argRelationId )
	{
		CFBamDelDepByDelDepIdxKey key = schema.getFactoryDelDep().newDelDepIdxKey();
		key.setRequiredRelationTenantId( argRelationTenantId );
		key.setRequiredRelationId( argRelationId );
		deleteDelSubDep1ByDelDepIdx( Authorization, key );
	}

	public void deleteDelSubDep1ByDelDepIdx( CFSecAuthorization Authorization,
		CFBamDelDepByDelDepIdxKey argKey )
	{
		CFBamDelSubDep1Buff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFBamDelSubDep1Buff> matchSet = new LinkedList<CFBamDelSubDep1Buff>();
		Iterator<CFBamDelSubDep1Buff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamDelSubDep1Buff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableDelSubDep1().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteDelSubDep1( Authorization, cur );
		}
	}

	public void deleteDelSubDep1ByIdIdx( CFSecAuthorization Authorization,
		long argTenantId,
		long argId )
	{
		CFBamScopePKey key = schema.getFactoryScope().newPKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredId( argId );
		deleteDelSubDep1ByIdIdx( Authorization, key );
	}

	public void deleteDelSubDep1ByIdIdx( CFSecAuthorization Authorization,
		CFBamScopePKey argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		CFBamDelSubDep1Buff cur;
		LinkedList<CFBamDelSubDep1Buff> matchSet = new LinkedList<CFBamDelSubDep1Buff>();
		Iterator<CFBamDelSubDep1Buff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamDelSubDep1Buff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableDelSubDep1().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteDelSubDep1( Authorization, cur );
		}
	}

	public void deleteDelSubDep1ByTenantIdx( CFSecAuthorization Authorization,
		long argTenantId )
	{
		CFBamScopeByTenantIdxKey key = schema.getFactoryScope().newTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteDelSubDep1ByTenantIdx( Authorization, key );
	}

	public void deleteDelSubDep1ByTenantIdx( CFSecAuthorization Authorization,
		CFBamScopeByTenantIdxKey argKey )
	{
		CFBamDelSubDep1Buff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFBamDelSubDep1Buff> matchSet = new LinkedList<CFBamDelSubDep1Buff>();
		Iterator<CFBamDelSubDep1Buff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamDelSubDep1Buff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableDelSubDep1().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteDelSubDep1( Authorization, cur );
		}
	}

	public void releasePreparedStatements() {
	}
}

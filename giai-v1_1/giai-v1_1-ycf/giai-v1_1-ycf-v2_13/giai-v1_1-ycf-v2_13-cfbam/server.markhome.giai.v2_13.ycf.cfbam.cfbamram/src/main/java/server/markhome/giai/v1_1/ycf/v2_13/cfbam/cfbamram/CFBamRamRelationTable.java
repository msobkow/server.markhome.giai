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
 *	CFBamRamRelationTable in-memory RAM DbIO implementation
 *	for Relation.
 */
public class CFBamRamRelationTable
	implements ICFBamRelationTable
{
	private ICFBamSchema schema;
	private Map< CFBamScopePKey,
				CFBamRelationBuff > dictByPKey
		= new HashMap< CFBamScopePKey,
				CFBamRelationBuff >();
	private Map< CFBamRelationByUNameIdxKey,
			CFBamRelationBuff > dictByUNameIdx
		= new HashMap< CFBamRelationByUNameIdxKey,
			CFBamRelationBuff >();
	private Map< CFBamRelationByRelnTenantIdxKey,
				Map< CFBamScopePKey,
					CFBamRelationBuff >> dictByRelnTenantIdx
		= new HashMap< CFBamRelationByRelnTenantIdxKey,
				Map< CFBamScopePKey,
					CFBamRelationBuff >>();
	private Map< CFBamRelationByRelTableIdxKey,
				Map< CFBamScopePKey,
					CFBamRelationBuff >> dictByRelTableIdx
		= new HashMap< CFBamRelationByRelTableIdxKey,
				Map< CFBamScopePKey,
					CFBamRelationBuff >>();
	private Map< CFBamRelationByCodeVisIdxKey,
				Map< CFBamScopePKey,
					CFBamRelationBuff >> dictByCodeVisIdx
		= new HashMap< CFBamRelationByCodeVisIdxKey,
				Map< CFBamScopePKey,
					CFBamRelationBuff >>();
	private Map< CFBamRelationByTableCodeVisIdxKey,
				Map< CFBamScopePKey,
					CFBamRelationBuff >> dictByTableCodeVisIdx
		= new HashMap< CFBamRelationByTableCodeVisIdxKey,
				Map< CFBamScopePKey,
					CFBamRelationBuff >>();
	private Map< CFBamRelationByDefSchemaIdxKey,
				Map< CFBamScopePKey,
					CFBamRelationBuff >> dictByDefSchemaIdx
		= new HashMap< CFBamRelationByDefSchemaIdxKey,
				Map< CFBamScopePKey,
					CFBamRelationBuff >>();
	private Map< CFBamRelationByFromKeyIdxKey,
				Map< CFBamScopePKey,
					CFBamRelationBuff >> dictByFromKeyIdx
		= new HashMap< CFBamRelationByFromKeyIdxKey,
				Map< CFBamScopePKey,
					CFBamRelationBuff >>();
	private Map< CFBamRelationByToTblIdxKey,
				Map< CFBamScopePKey,
					CFBamRelationBuff >> dictByToTblIdx
		= new HashMap< CFBamRelationByToTblIdxKey,
				Map< CFBamScopePKey,
					CFBamRelationBuff >>();
	private Map< CFBamRelationByToKeyIdxKey,
				Map< CFBamScopePKey,
					CFBamRelationBuff >> dictByToKeyIdx
		= new HashMap< CFBamRelationByToKeyIdxKey,
				Map< CFBamScopePKey,
					CFBamRelationBuff >>();
	private Map< CFBamRelationByNarrowedIdxKey,
				Map< CFBamScopePKey,
					CFBamRelationBuff >> dictByNarrowedIdx
		= new HashMap< CFBamRelationByNarrowedIdxKey,
				Map< CFBamScopePKey,
					CFBamRelationBuff >>();

	public CFBamRamRelationTable( ICFBamSchema argSchema ) {
		schema = argSchema;
	}

	public void createRelation( CFSecAuthorization Authorization,
		CFBamRelationBuff Buff )
	{
		final String S_ProcName = "createRelation";
		schema.getTableScope().createScope( Authorization,
			Buff );
		CFBamScopePKey pkey = schema.getFactoryScope().newPKey();
		pkey.setClassCode( Buff.getClassCode() );
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredId( Buff.getRequiredId() );
		CFBamRelationByUNameIdxKey keyUNameIdx = schema.getFactoryRelation().newUNameIdxKey();
		keyUNameIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keyUNameIdx.setRequiredTableId( Buff.getRequiredTableId() );
		keyUNameIdx.setRequiredName( Buff.getRequiredName() );

		CFBamRelationByRelnTenantIdxKey keyRelnTenantIdx = schema.getFactoryRelation().newRelnTenantIdxKey();
		keyRelnTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		CFBamRelationByRelTableIdxKey keyRelTableIdx = schema.getFactoryRelation().newRelTableIdxKey();
		keyRelTableIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keyRelTableIdx.setRequiredTableId( Buff.getRequiredTableId() );

		CFBamRelationByCodeVisIdxKey keyCodeVisIdx = schema.getFactoryRelation().newCodeVisIdxKey();
		keyCodeVisIdx.setRequiredCodeVis( Buff.getRequiredCodeVis() );

		CFBamRelationByTableCodeVisIdxKey keyTableCodeVisIdx = schema.getFactoryRelation().newTableCodeVisIdxKey();
		keyTableCodeVisIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keyTableCodeVisIdx.setRequiredTableId( Buff.getRequiredTableId() );
		keyTableCodeVisIdx.setRequiredCodeVis( Buff.getRequiredCodeVis() );

		CFBamRelationByDefSchemaIdxKey keyDefSchemaIdx = schema.getFactoryRelation().newDefSchemaIdxKey();
		keyDefSchemaIdx.setOptionalDefSchemaTenantId( Buff.getOptionalDefSchemaTenantId() );
		keyDefSchemaIdx.setOptionalDefSchemaId( Buff.getOptionalDefSchemaId() );

		CFBamRelationByFromKeyIdxKey keyFromKeyIdx = schema.getFactoryRelation().newFromKeyIdxKey();
		keyFromKeyIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keyFromKeyIdx.setRequiredFromIndexId( Buff.getRequiredFromIndexId() );

		CFBamRelationByToTblIdxKey keyToTblIdx = schema.getFactoryRelation().newToTblIdxKey();
		keyToTblIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keyToTblIdx.setRequiredToTableId( Buff.getRequiredToTableId() );

		CFBamRelationByToKeyIdxKey keyToKeyIdx = schema.getFactoryRelation().newToKeyIdxKey();
		keyToKeyIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keyToKeyIdx.setRequiredToIndexId( Buff.getRequiredToIndexId() );

		CFBamRelationByNarrowedIdxKey keyNarrowedIdx = schema.getFactoryRelation().newNarrowedIdxKey();
		keyNarrowedIdx.setOptionalNarrowedTenantId( Buff.getOptionalNarrowedTenantId() );
		keyNarrowedIdx.setOptionalNarrowedId( Buff.getOptionalNarrowedId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFLibPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUNameIdx.containsKey( keyUNameIdx ) ) {
			throw new CFLibUniqueIndexViolationException( getClass(),
				S_ProcName,
				"RelationUNameIdx",
				keyUNameIdx );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableScope().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						S_ProcName,
						"Superclass",
						"SuperClass",
						"Scope",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableTable().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredTableId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"FromTable",
						"Table",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableTenant().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						S_ProcName,
						"Owner",
						"RelTenant",
						"Tenant",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableIndex().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredFromIndexId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						S_ProcName,
						"Lookup",
						"FromIndex",
						"Index",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableTable().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredToTableId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						S_ProcName,
						"Lookup",
						"ToTable",
						"Table",
						null );
				}
			}
		}

		{
			boolean allNull = true;
			allNull = false;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableIndex().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredToIndexId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						S_ProcName,
						"Lookup",
						"ToIndex",
						"Index",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		dictByUNameIdx.put( keyUNameIdx, Buff );

		Map< CFBamScopePKey, CFBamRelationBuff > subdictRelnTenantIdx;
		if( dictByRelnTenantIdx.containsKey( keyRelnTenantIdx ) ) {
			subdictRelnTenantIdx = dictByRelnTenantIdx.get( keyRelnTenantIdx );
		}
		else {
			subdictRelnTenantIdx = new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByRelnTenantIdx.put( keyRelnTenantIdx, subdictRelnTenantIdx );
		}
		subdictRelnTenantIdx.put( pkey, Buff );

		Map< CFBamScopePKey, CFBamRelationBuff > subdictRelTableIdx;
		if( dictByRelTableIdx.containsKey( keyRelTableIdx ) ) {
			subdictRelTableIdx = dictByRelTableIdx.get( keyRelTableIdx );
		}
		else {
			subdictRelTableIdx = new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByRelTableIdx.put( keyRelTableIdx, subdictRelTableIdx );
		}
		subdictRelTableIdx.put( pkey, Buff );

		Map< CFBamScopePKey, CFBamRelationBuff > subdictCodeVisIdx;
		if( dictByCodeVisIdx.containsKey( keyCodeVisIdx ) ) {
			subdictCodeVisIdx = dictByCodeVisIdx.get( keyCodeVisIdx );
		}
		else {
			subdictCodeVisIdx = new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByCodeVisIdx.put( keyCodeVisIdx, subdictCodeVisIdx );
		}
		subdictCodeVisIdx.put( pkey, Buff );

		Map< CFBamScopePKey, CFBamRelationBuff > subdictTableCodeVisIdx;
		if( dictByTableCodeVisIdx.containsKey( keyTableCodeVisIdx ) ) {
			subdictTableCodeVisIdx = dictByTableCodeVisIdx.get( keyTableCodeVisIdx );
		}
		else {
			subdictTableCodeVisIdx = new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByTableCodeVisIdx.put( keyTableCodeVisIdx, subdictTableCodeVisIdx );
		}
		subdictTableCodeVisIdx.put( pkey, Buff );

		Map< CFBamScopePKey, CFBamRelationBuff > subdictDefSchemaIdx;
		if( dictByDefSchemaIdx.containsKey( keyDefSchemaIdx ) ) {
			subdictDefSchemaIdx = dictByDefSchemaIdx.get( keyDefSchemaIdx );
		}
		else {
			subdictDefSchemaIdx = new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByDefSchemaIdx.put( keyDefSchemaIdx, subdictDefSchemaIdx );
		}
		subdictDefSchemaIdx.put( pkey, Buff );

		Map< CFBamScopePKey, CFBamRelationBuff > subdictFromKeyIdx;
		if( dictByFromKeyIdx.containsKey( keyFromKeyIdx ) ) {
			subdictFromKeyIdx = dictByFromKeyIdx.get( keyFromKeyIdx );
		}
		else {
			subdictFromKeyIdx = new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByFromKeyIdx.put( keyFromKeyIdx, subdictFromKeyIdx );
		}
		subdictFromKeyIdx.put( pkey, Buff );

		Map< CFBamScopePKey, CFBamRelationBuff > subdictToTblIdx;
		if( dictByToTblIdx.containsKey( keyToTblIdx ) ) {
			subdictToTblIdx = dictByToTblIdx.get( keyToTblIdx );
		}
		else {
			subdictToTblIdx = new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByToTblIdx.put( keyToTblIdx, subdictToTblIdx );
		}
		subdictToTblIdx.put( pkey, Buff );

		Map< CFBamScopePKey, CFBamRelationBuff > subdictToKeyIdx;
		if( dictByToKeyIdx.containsKey( keyToKeyIdx ) ) {
			subdictToKeyIdx = dictByToKeyIdx.get( keyToKeyIdx );
		}
		else {
			subdictToKeyIdx = new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByToKeyIdx.put( keyToKeyIdx, subdictToKeyIdx );
		}
		subdictToKeyIdx.put( pkey, Buff );

		Map< CFBamScopePKey, CFBamRelationBuff > subdictNarrowedIdx;
		if( dictByNarrowedIdx.containsKey( keyNarrowedIdx ) ) {
			subdictNarrowedIdx = dictByNarrowedIdx.get( keyNarrowedIdx );
		}
		else {
			subdictNarrowedIdx = new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByNarrowedIdx.put( keyNarrowedIdx, subdictNarrowedIdx );
		}
		subdictNarrowedIdx.put( pkey, Buff );

	}

	public CFBamRelationBuff readDerived( CFSecAuthorization Authorization,
		CFBamScopePKey PKey )
	{
		final String S_ProcName = "CFBamRamRelation.readDerived";
		CFBamScopePKey key = schema.getFactoryScope().newPKey();
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredId( PKey.getRequiredId() );
		CFBamRelationBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFBamRelationBuff lockDerived( CFSecAuthorization Authorization,
		CFBamScopePKey PKey )
	{
		final String S_ProcName = "CFBamRamRelation.readDerived";
		CFBamScopePKey key = schema.getFactoryScope().newPKey();
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredId( PKey.getRequiredId() );
		CFBamRelationBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFBamRelationBuff[] readAllDerived( CFSecAuthorization Authorization ) {
		final String S_ProcName = "CFBamRamRelation.readAllDerived";
		CFBamRelationBuff[] retList = new CFBamRelationBuff[ dictByPKey.values().size() ];
		Iterator< CFBamRelationBuff > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	public CFBamRelationBuff[] readDerivedByTenantIdx( CFSecAuthorization Authorization,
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
			ArrayList<CFBamRelationBuff> filteredList = new ArrayList<CFBamRelationBuff>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof CFBamRelationBuff ) ) {
					filteredList.add( (CFBamRelationBuff)buff );
				}
			}
			return( filteredList.toArray( new CFBamRelationBuff[0] ) );
		}
	}

	public CFBamRelationBuff readDerivedByUNameIdx( CFSecAuthorization Authorization,
		long TenantId,
		long TableId,
		String Name )
	{
		final String S_ProcName = "CFBamRamRelation.readDerivedByUNameIdx";
		CFBamRelationByUNameIdxKey key = schema.getFactoryRelation().newUNameIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTableId( TableId );
		key.setRequiredName( Name );

		CFBamRelationBuff buff;
		if( dictByUNameIdx.containsKey( key ) ) {
			buff = dictByUNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFBamRelationBuff[] readDerivedByRelnTenantIdx( CFSecAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "CFBamRamRelation.readDerivedByRelnTenantIdx";
		CFBamRelationByRelnTenantIdxKey key = schema.getFactoryRelation().newRelnTenantIdxKey();
		key.setRequiredTenantId( TenantId );

		CFBamRelationBuff[] recArray;
		if( dictByRelnTenantIdx.containsKey( key ) ) {
			Map< CFBamScopePKey, CFBamRelationBuff > subdictRelnTenantIdx
				= dictByRelnTenantIdx.get( key );
			recArray = new CFBamRelationBuff[ subdictRelnTenantIdx.size() ];
			Iterator< CFBamRelationBuff > iter = subdictRelnTenantIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< CFBamScopePKey, CFBamRelationBuff > subdictRelnTenantIdx
				= new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByRelnTenantIdx.put( key, subdictRelnTenantIdx );
			recArray = new CFBamRelationBuff[0];
		}
		return( recArray );
	}

	public CFBamRelationBuff[] readDerivedByRelTableIdx( CFSecAuthorization Authorization,
		long TenantId,
		long TableId )
	{
		final String S_ProcName = "CFBamRamRelation.readDerivedByRelTableIdx";
		CFBamRelationByRelTableIdxKey key = schema.getFactoryRelation().newRelTableIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTableId( TableId );

		CFBamRelationBuff[] recArray;
		if( dictByRelTableIdx.containsKey( key ) ) {
			Map< CFBamScopePKey, CFBamRelationBuff > subdictRelTableIdx
				= dictByRelTableIdx.get( key );
			recArray = new CFBamRelationBuff[ subdictRelTableIdx.size() ];
			Iterator< CFBamRelationBuff > iter = subdictRelTableIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< CFBamScopePKey, CFBamRelationBuff > subdictRelTableIdx
				= new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByRelTableIdx.put( key, subdictRelTableIdx );
			recArray = new CFBamRelationBuff[0];
		}
		return( recArray );
	}

	public CFBamRelationBuff[] readDerivedByCodeVisIdx( CFSecAuthorization Authorization,
		ICFBamSchema.CodeVisibilityEnum CodeVis )
	{
		final String S_ProcName = "CFBamRamRelation.readDerivedByCodeVisIdx";
		CFBamRelationByCodeVisIdxKey key = schema.getFactoryRelation().newCodeVisIdxKey();
		key.setRequiredCodeVis( CodeVis );

		CFBamRelationBuff[] recArray;
		if( dictByCodeVisIdx.containsKey( key ) ) {
			Map< CFBamScopePKey, CFBamRelationBuff > subdictCodeVisIdx
				= dictByCodeVisIdx.get( key );
			recArray = new CFBamRelationBuff[ subdictCodeVisIdx.size() ];
			Iterator< CFBamRelationBuff > iter = subdictCodeVisIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< CFBamScopePKey, CFBamRelationBuff > subdictCodeVisIdx
				= new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByCodeVisIdx.put( key, subdictCodeVisIdx );
			recArray = new CFBamRelationBuff[0];
		}
		return( recArray );
	}

	public CFBamRelationBuff[] readDerivedByTableCodeVisIdx( CFSecAuthorization Authorization,
		long TenantId,
		long TableId,
		ICFBamSchema.CodeVisibilityEnum CodeVis )
	{
		final String S_ProcName = "CFBamRamRelation.readDerivedByTableCodeVisIdx";
		CFBamRelationByTableCodeVisIdxKey key = schema.getFactoryRelation().newTableCodeVisIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTableId( TableId );
		key.setRequiredCodeVis( CodeVis );

		CFBamRelationBuff[] recArray;
		if( dictByTableCodeVisIdx.containsKey( key ) ) {
			Map< CFBamScopePKey, CFBamRelationBuff > subdictTableCodeVisIdx
				= dictByTableCodeVisIdx.get( key );
			recArray = new CFBamRelationBuff[ subdictTableCodeVisIdx.size() ];
			Iterator< CFBamRelationBuff > iter = subdictTableCodeVisIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< CFBamScopePKey, CFBamRelationBuff > subdictTableCodeVisIdx
				= new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByTableCodeVisIdx.put( key, subdictTableCodeVisIdx );
			recArray = new CFBamRelationBuff[0];
		}
		return( recArray );
	}

	public CFBamRelationBuff[] readDerivedByDefSchemaIdx( CFSecAuthorization Authorization,
		Long DefSchemaTenantId,
		Long DefSchemaId )
	{
		final String S_ProcName = "CFBamRamRelation.readDerivedByDefSchemaIdx";
		CFBamRelationByDefSchemaIdxKey key = schema.getFactoryRelation().newDefSchemaIdxKey();
		key.setOptionalDefSchemaTenantId( DefSchemaTenantId );
		key.setOptionalDefSchemaId( DefSchemaId );

		CFBamRelationBuff[] recArray;
		if( dictByDefSchemaIdx.containsKey( key ) ) {
			Map< CFBamScopePKey, CFBamRelationBuff > subdictDefSchemaIdx
				= dictByDefSchemaIdx.get( key );
			recArray = new CFBamRelationBuff[ subdictDefSchemaIdx.size() ];
			Iterator< CFBamRelationBuff > iter = subdictDefSchemaIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< CFBamScopePKey, CFBamRelationBuff > subdictDefSchemaIdx
				= new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByDefSchemaIdx.put( key, subdictDefSchemaIdx );
			recArray = new CFBamRelationBuff[0];
		}
		return( recArray );
	}

	public CFBamRelationBuff[] readDerivedByFromKeyIdx( CFSecAuthorization Authorization,
		long TenantId,
		long FromIndexId )
	{
		final String S_ProcName = "CFBamRamRelation.readDerivedByFromKeyIdx";
		CFBamRelationByFromKeyIdxKey key = schema.getFactoryRelation().newFromKeyIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredFromIndexId( FromIndexId );

		CFBamRelationBuff[] recArray;
		if( dictByFromKeyIdx.containsKey( key ) ) {
			Map< CFBamScopePKey, CFBamRelationBuff > subdictFromKeyIdx
				= dictByFromKeyIdx.get( key );
			recArray = new CFBamRelationBuff[ subdictFromKeyIdx.size() ];
			Iterator< CFBamRelationBuff > iter = subdictFromKeyIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< CFBamScopePKey, CFBamRelationBuff > subdictFromKeyIdx
				= new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByFromKeyIdx.put( key, subdictFromKeyIdx );
			recArray = new CFBamRelationBuff[0];
		}
		return( recArray );
	}

	public CFBamRelationBuff[] readDerivedByToTblIdx( CFSecAuthorization Authorization,
		long TenantId,
		long ToTableId )
	{
		final String S_ProcName = "CFBamRamRelation.readDerivedByToTblIdx";
		CFBamRelationByToTblIdxKey key = schema.getFactoryRelation().newToTblIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredToTableId( ToTableId );

		CFBamRelationBuff[] recArray;
		if( dictByToTblIdx.containsKey( key ) ) {
			Map< CFBamScopePKey, CFBamRelationBuff > subdictToTblIdx
				= dictByToTblIdx.get( key );
			recArray = new CFBamRelationBuff[ subdictToTblIdx.size() ];
			Iterator< CFBamRelationBuff > iter = subdictToTblIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< CFBamScopePKey, CFBamRelationBuff > subdictToTblIdx
				= new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByToTblIdx.put( key, subdictToTblIdx );
			recArray = new CFBamRelationBuff[0];
		}
		return( recArray );
	}

	public CFBamRelationBuff[] readDerivedByToKeyIdx( CFSecAuthorization Authorization,
		long TenantId,
		long ToIndexId )
	{
		final String S_ProcName = "CFBamRamRelation.readDerivedByToKeyIdx";
		CFBamRelationByToKeyIdxKey key = schema.getFactoryRelation().newToKeyIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredToIndexId( ToIndexId );

		CFBamRelationBuff[] recArray;
		if( dictByToKeyIdx.containsKey( key ) ) {
			Map< CFBamScopePKey, CFBamRelationBuff > subdictToKeyIdx
				= dictByToKeyIdx.get( key );
			recArray = new CFBamRelationBuff[ subdictToKeyIdx.size() ];
			Iterator< CFBamRelationBuff > iter = subdictToKeyIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< CFBamScopePKey, CFBamRelationBuff > subdictToKeyIdx
				= new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByToKeyIdx.put( key, subdictToKeyIdx );
			recArray = new CFBamRelationBuff[0];
		}
		return( recArray );
	}

	public CFBamRelationBuff[] readDerivedByNarrowedIdx( CFSecAuthorization Authorization,
		Long NarrowedTenantId,
		Long NarrowedId )
	{
		final String S_ProcName = "CFBamRamRelation.readDerivedByNarrowedIdx";
		CFBamRelationByNarrowedIdxKey key = schema.getFactoryRelation().newNarrowedIdxKey();
		key.setOptionalNarrowedTenantId( NarrowedTenantId );
		key.setOptionalNarrowedId( NarrowedId );

		CFBamRelationBuff[] recArray;
		if( dictByNarrowedIdx.containsKey( key ) ) {
			Map< CFBamScopePKey, CFBamRelationBuff > subdictNarrowedIdx
				= dictByNarrowedIdx.get( key );
			recArray = new CFBamRelationBuff[ subdictNarrowedIdx.size() ];
			Iterator< CFBamRelationBuff > iter = subdictNarrowedIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< CFBamScopePKey, CFBamRelationBuff > subdictNarrowedIdx
				= new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByNarrowedIdx.put( key, subdictNarrowedIdx );
			recArray = new CFBamRelationBuff[0];
		}
		return( recArray );
	}

	public CFBamRelationBuff readDerivedByIdIdx( CFSecAuthorization Authorization,
		long TenantId,
		long Id )
	{
		final String S_ProcName = "CFBamRamScope.readDerivedByIdIdx() ";
		CFBamScopePKey key = schema.getFactoryScope().newPKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredId( Id );

		CFBamRelationBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFBamRelationBuff readBuff( CFSecAuthorization Authorization,
		CFBamScopePKey PKey )
	{
		final String S_ProcName = "CFBamRamRelation.readBuff";
		CFBamRelationBuff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a838" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFBamRelationBuff lockBuff( CFSecAuthorization Authorization,
		CFBamScopePKey PKey )
	{
		final String S_ProcName = "lockBuff";
		CFBamRelationBuff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a838" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFBamRelationBuff[] readAllBuff( CFSecAuthorization Authorization )
	{
		final String S_ProcName = "CFBamRamRelation.readAllBuff";
		CFBamRelationBuff buff;
		ArrayList<CFBamRelationBuff> filteredList = new ArrayList<CFBamRelationBuff>();
		CFBamRelationBuff[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a838" ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new CFBamRelationBuff[0] ) );
	}

	public CFBamRelationBuff readBuffByIdIdx( CFSecAuthorization Authorization,
		long TenantId,
		long Id )
	{
		final String S_ProcName = "CFBamRamScope.readBuffByIdIdx() ";
		CFBamRelationBuff buff = readDerivedByIdIdx( Authorization,
			TenantId,
			Id );
		if( ( buff != null ) && buff.getClassCode().equals( "a801" ) ) {
			return( (CFBamRelationBuff)buff );
		}
		else {
			return( null );
		}
	}

	public CFBamRelationBuff[] readBuffByTenantIdx( CFSecAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "CFBamRamScope.readBuffByTenantIdx() ";
		CFBamRelationBuff buff;
		ArrayList<CFBamRelationBuff> filteredList = new ArrayList<CFBamRelationBuff>();
		CFBamRelationBuff[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a801" ) ) {
				filteredList.add( (CFBamRelationBuff)buff );
			}
		}
		return( filteredList.toArray( new CFBamRelationBuff[0] ) );
	}

	public CFBamRelationBuff readBuffByUNameIdx( CFSecAuthorization Authorization,
		long TenantId,
		long TableId,
		String Name )
	{
		final String S_ProcName = "CFBamRamRelation.readBuffByUNameIdx() ";
		CFBamRelationBuff buff = readDerivedByUNameIdx( Authorization,
			TenantId,
			TableId,
			Name );
		if( ( buff != null ) && buff.getClassCode().equals( "a838" ) ) {
			return( (CFBamRelationBuff)buff );
		}
		else {
			return( null );
		}
	}

	public CFBamRelationBuff[] readBuffByRelnTenantIdx( CFSecAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "CFBamRamRelation.readBuffByRelnTenantIdx() ";
		CFBamRelationBuff buff;
		ArrayList<CFBamRelationBuff> filteredList = new ArrayList<CFBamRelationBuff>();
		CFBamRelationBuff[] buffList = readDerivedByRelnTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a838" ) ) {
				filteredList.add( (CFBamRelationBuff)buff );
			}
		}
		return( filteredList.toArray( new CFBamRelationBuff[0] ) );
	}

	public CFBamRelationBuff[] readBuffByRelTableIdx( CFSecAuthorization Authorization,
		long TenantId,
		long TableId )
	{
		final String S_ProcName = "CFBamRamRelation.readBuffByRelTableIdx() ";
		CFBamRelationBuff buff;
		ArrayList<CFBamRelationBuff> filteredList = new ArrayList<CFBamRelationBuff>();
		CFBamRelationBuff[] buffList = readDerivedByRelTableIdx( Authorization,
			TenantId,
			TableId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a838" ) ) {
				filteredList.add( (CFBamRelationBuff)buff );
			}
		}
		return( filteredList.toArray( new CFBamRelationBuff[0] ) );
	}

	public CFBamRelationBuff[] readBuffByCodeVisIdx( CFSecAuthorization Authorization,
		ICFBamSchema.CodeVisibilityEnum CodeVis )
	{
		final String S_ProcName = "CFBamRamRelation.readBuffByCodeVisIdx() ";
		CFBamRelationBuff buff;
		ArrayList<CFBamRelationBuff> filteredList = new ArrayList<CFBamRelationBuff>();
		CFBamRelationBuff[] buffList = readDerivedByCodeVisIdx( Authorization,
			CodeVis );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a838" ) ) {
				filteredList.add( (CFBamRelationBuff)buff );
			}
		}
		return( filteredList.toArray( new CFBamRelationBuff[0] ) );
	}

	public CFBamRelationBuff[] readBuffByTableCodeVisIdx( CFSecAuthorization Authorization,
		long TenantId,
		long TableId,
		ICFBamSchema.CodeVisibilityEnum CodeVis )
	{
		final String S_ProcName = "CFBamRamRelation.readBuffByTableCodeVisIdx() ";
		CFBamRelationBuff buff;
		ArrayList<CFBamRelationBuff> filteredList = new ArrayList<CFBamRelationBuff>();
		CFBamRelationBuff[] buffList = readDerivedByTableCodeVisIdx( Authorization,
			TenantId,
			TableId,
			CodeVis );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a838" ) ) {
				filteredList.add( (CFBamRelationBuff)buff );
			}
		}
		return( filteredList.toArray( new CFBamRelationBuff[0] ) );
	}

	public CFBamRelationBuff[] readBuffByDefSchemaIdx( CFSecAuthorization Authorization,
		Long DefSchemaTenantId,
		Long DefSchemaId )
	{
		final String S_ProcName = "CFBamRamRelation.readBuffByDefSchemaIdx() ";
		CFBamRelationBuff buff;
		ArrayList<CFBamRelationBuff> filteredList = new ArrayList<CFBamRelationBuff>();
		CFBamRelationBuff[] buffList = readDerivedByDefSchemaIdx( Authorization,
			DefSchemaTenantId,
			DefSchemaId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a838" ) ) {
				filteredList.add( (CFBamRelationBuff)buff );
			}
		}
		return( filteredList.toArray( new CFBamRelationBuff[0] ) );
	}

	public CFBamRelationBuff[] readBuffByFromKeyIdx( CFSecAuthorization Authorization,
		long TenantId,
		long FromIndexId )
	{
		final String S_ProcName = "CFBamRamRelation.readBuffByFromKeyIdx() ";
		CFBamRelationBuff buff;
		ArrayList<CFBamRelationBuff> filteredList = new ArrayList<CFBamRelationBuff>();
		CFBamRelationBuff[] buffList = readDerivedByFromKeyIdx( Authorization,
			TenantId,
			FromIndexId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a838" ) ) {
				filteredList.add( (CFBamRelationBuff)buff );
			}
		}
		return( filteredList.toArray( new CFBamRelationBuff[0] ) );
	}

	public CFBamRelationBuff[] readBuffByToTblIdx( CFSecAuthorization Authorization,
		long TenantId,
		long ToTableId )
	{
		final String S_ProcName = "CFBamRamRelation.readBuffByToTblIdx() ";
		CFBamRelationBuff buff;
		ArrayList<CFBamRelationBuff> filteredList = new ArrayList<CFBamRelationBuff>();
		CFBamRelationBuff[] buffList = readDerivedByToTblIdx( Authorization,
			TenantId,
			ToTableId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a838" ) ) {
				filteredList.add( (CFBamRelationBuff)buff );
			}
		}
		return( filteredList.toArray( new CFBamRelationBuff[0] ) );
	}

	public CFBamRelationBuff[] readBuffByToKeyIdx( CFSecAuthorization Authorization,
		long TenantId,
		long ToIndexId )
	{
		final String S_ProcName = "CFBamRamRelation.readBuffByToKeyIdx() ";
		CFBamRelationBuff buff;
		ArrayList<CFBamRelationBuff> filteredList = new ArrayList<CFBamRelationBuff>();
		CFBamRelationBuff[] buffList = readDerivedByToKeyIdx( Authorization,
			TenantId,
			ToIndexId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a838" ) ) {
				filteredList.add( (CFBamRelationBuff)buff );
			}
		}
		return( filteredList.toArray( new CFBamRelationBuff[0] ) );
	}

	public CFBamRelationBuff[] readBuffByNarrowedIdx( CFSecAuthorization Authorization,
		Long NarrowedTenantId,
		Long NarrowedId )
	{
		final String S_ProcName = "CFBamRamRelation.readBuffByNarrowedIdx() ";
		CFBamRelationBuff buff;
		ArrayList<CFBamRelationBuff> filteredList = new ArrayList<CFBamRelationBuff>();
		CFBamRelationBuff[] buffList = readDerivedByNarrowedIdx( Authorization,
			NarrowedTenantId,
			NarrowedId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a838" ) ) {
				filteredList.add( (CFBamRelationBuff)buff );
			}
		}
		return( filteredList.toArray( new CFBamRelationBuff[0] ) );
	}

	/**
	 *	Read a page array of the specific Relation buffer instances identified by the duplicate key RelnTenantIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argTenantId	The Relation key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	public CFBamRelationBuff[] pageBuffByRelnTenantIdx( CFSecAuthorization Authorization,
		long TenantId,
		Long priorTenantId,
		Long priorId )
	{
		final String S_ProcName = "pageBuffByRelnTenantIdx";
		throw new CFLibNotImplementedYetException( getClass(), S_ProcName );
	}

	/**
	 *	Read a page array of the specific Relation buffer instances identified by the duplicate key RelTableIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argTenantId	The Relation key attribute of the instance generating the id.
	 *
	 *	@param	argTableId	The Relation key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	public CFBamRelationBuff[] pageBuffByRelTableIdx( CFSecAuthorization Authorization,
		long TenantId,
		long TableId,
		Long priorTenantId,
		Long priorId )
	{
		final String S_ProcName = "pageBuffByRelTableIdx";
		throw new CFLibNotImplementedYetException( getClass(), S_ProcName );
	}

	/**
	 *	Read a page array of the specific Relation buffer instances identified by the duplicate key CodeVisIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argCodeVis	The Relation key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	public CFBamRelationBuff[] pageBuffByCodeVisIdx( CFSecAuthorization Authorization,
		ICFBamSchema.CodeVisibilityEnum CodeVis,
		Long priorTenantId,
		Long priorId )
	{
		final String S_ProcName = "pageBuffByCodeVisIdx";
		throw new CFLibNotImplementedYetException( getClass(), S_ProcName );
	}

	/**
	 *	Read a page array of the specific Relation buffer instances identified by the duplicate key TableCodeVisIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argTenantId	The Relation key attribute of the instance generating the id.
	 *
	 *	@param	argTableId	The Relation key attribute of the instance generating the id.
	 *
	 *	@param	argCodeVis	The Relation key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	public CFBamRelationBuff[] pageBuffByTableCodeVisIdx( CFSecAuthorization Authorization,
		long TenantId,
		long TableId,
		ICFBamSchema.CodeVisibilityEnum CodeVis,
		Long priorTenantId,
		Long priorId )
	{
		final String S_ProcName = "pageBuffByTableCodeVisIdx";
		throw new CFLibNotImplementedYetException( getClass(), S_ProcName );
	}

	/**
	 *	Read a page array of the specific Relation buffer instances identified by the duplicate key DefSchemaIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argDefSchemaTenantId	The Relation key attribute of the instance generating the id.
	 *
	 *	@param	argDefSchemaId	The Relation key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	public CFBamRelationBuff[] pageBuffByDefSchemaIdx( CFSecAuthorization Authorization,
		Long DefSchemaTenantId,
		Long DefSchemaId,
		Long priorTenantId,
		Long priorId )
	{
		final String S_ProcName = "pageBuffByDefSchemaIdx";
		throw new CFLibNotImplementedYetException( getClass(), S_ProcName );
	}

	/**
	 *	Read a page array of the specific Relation buffer instances identified by the duplicate key FromKeyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argTenantId	The Relation key attribute of the instance generating the id.
	 *
	 *	@param	argFromIndexId	The Relation key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	public CFBamRelationBuff[] pageBuffByFromKeyIdx( CFSecAuthorization Authorization,
		long TenantId,
		long FromIndexId,
		Long priorTenantId,
		Long priorId )
	{
		final String S_ProcName = "pageBuffByFromKeyIdx";
		throw new CFLibNotImplementedYetException( getClass(), S_ProcName );
	}

	/**
	 *	Read a page array of the specific Relation buffer instances identified by the duplicate key ToTblIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argTenantId	The Relation key attribute of the instance generating the id.
	 *
	 *	@param	argToTableId	The Relation key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	public CFBamRelationBuff[] pageBuffByToTblIdx( CFSecAuthorization Authorization,
		long TenantId,
		long ToTableId,
		Long priorTenantId,
		Long priorId )
	{
		final String S_ProcName = "pageBuffByToTblIdx";
		throw new CFLibNotImplementedYetException( getClass(), S_ProcName );
	}

	/**
	 *	Read a page array of the specific Relation buffer instances identified by the duplicate key ToKeyIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argTenantId	The Relation key attribute of the instance generating the id.
	 *
	 *	@param	argToIndexId	The Relation key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	public CFBamRelationBuff[] pageBuffByToKeyIdx( CFSecAuthorization Authorization,
		long TenantId,
		long ToIndexId,
		Long priorTenantId,
		Long priorId )
	{
		final String S_ProcName = "pageBuffByToKeyIdx";
		throw new CFLibNotImplementedYetException( getClass(), S_ProcName );
	}

	/**
	 *	Read a page array of the specific Relation buffer instances identified by the duplicate key NarrowedIdx.
	 *
	 *	@param	Authorization	The session authorization information.
	 *
	 *	@param	argNarrowedTenantId	The Relation key attribute of the instance generating the id.
	 *
	 *	@param	argNarrowedId	The Relation key attribute of the instance generating the id.
	 *
	 *	@return An array of derived buffer instances for the specified key, potentially with 0 elements in the set.
	 *
	 *	@throws	CFLibNotSupportedException thrown by client-side implementations.
	 */
	public CFBamRelationBuff[] pageBuffByNarrowedIdx( CFSecAuthorization Authorization,
		Long NarrowedTenantId,
		Long NarrowedId,
		Long priorTenantId,
		Long priorId )
	{
		final String S_ProcName = "pageBuffByNarrowedIdx";
		throw new CFLibNotImplementedYetException( getClass(), S_ProcName );
	}

	public void updateRelation( CFSecAuthorization Authorization,
		CFBamRelationBuff Buff )
	{
		schema.getTableScope().updateScope( Authorization,
			Buff );
		CFBamScopePKey pkey = schema.getFactoryScope().newPKey();
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredId( Buff.getRequiredId() );
		CFBamRelationBuff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFLibStaleCacheDetectedException( getClass(),
				"updateRelation",
				"Existing record not found",
				"Relation",
				pkey );
		}
		CFBamRelationByUNameIdxKey existingKeyUNameIdx = schema.getFactoryRelation().newUNameIdxKey();
		existingKeyUNameIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeyUNameIdx.setRequiredTableId( existing.getRequiredTableId() );
		existingKeyUNameIdx.setRequiredName( existing.getRequiredName() );

		CFBamRelationByUNameIdxKey newKeyUNameIdx = schema.getFactoryRelation().newUNameIdxKey();
		newKeyUNameIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeyUNameIdx.setRequiredTableId( Buff.getRequiredTableId() );
		newKeyUNameIdx.setRequiredName( Buff.getRequiredName() );

		CFBamRelationByRelnTenantIdxKey existingKeyRelnTenantIdx = schema.getFactoryRelation().newRelnTenantIdxKey();
		existingKeyRelnTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		CFBamRelationByRelnTenantIdxKey newKeyRelnTenantIdx = schema.getFactoryRelation().newRelnTenantIdxKey();
		newKeyRelnTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		CFBamRelationByRelTableIdxKey existingKeyRelTableIdx = schema.getFactoryRelation().newRelTableIdxKey();
		existingKeyRelTableIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeyRelTableIdx.setRequiredTableId( existing.getRequiredTableId() );

		CFBamRelationByRelTableIdxKey newKeyRelTableIdx = schema.getFactoryRelation().newRelTableIdxKey();
		newKeyRelTableIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeyRelTableIdx.setRequiredTableId( Buff.getRequiredTableId() );

		CFBamRelationByCodeVisIdxKey existingKeyCodeVisIdx = schema.getFactoryRelation().newCodeVisIdxKey();
		existingKeyCodeVisIdx.setRequiredCodeVis( existing.getRequiredCodeVis() );

		CFBamRelationByCodeVisIdxKey newKeyCodeVisIdx = schema.getFactoryRelation().newCodeVisIdxKey();
		newKeyCodeVisIdx.setRequiredCodeVis( Buff.getRequiredCodeVis() );

		CFBamRelationByTableCodeVisIdxKey existingKeyTableCodeVisIdx = schema.getFactoryRelation().newTableCodeVisIdxKey();
		existingKeyTableCodeVisIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeyTableCodeVisIdx.setRequiredTableId( existing.getRequiredTableId() );
		existingKeyTableCodeVisIdx.setRequiredCodeVis( existing.getRequiredCodeVis() );

		CFBamRelationByTableCodeVisIdxKey newKeyTableCodeVisIdx = schema.getFactoryRelation().newTableCodeVisIdxKey();
		newKeyTableCodeVisIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeyTableCodeVisIdx.setRequiredTableId( Buff.getRequiredTableId() );
		newKeyTableCodeVisIdx.setRequiredCodeVis( Buff.getRequiredCodeVis() );

		CFBamRelationByDefSchemaIdxKey existingKeyDefSchemaIdx = schema.getFactoryRelation().newDefSchemaIdxKey();
		existingKeyDefSchemaIdx.setOptionalDefSchemaTenantId( existing.getOptionalDefSchemaTenantId() );
		existingKeyDefSchemaIdx.setOptionalDefSchemaId( existing.getOptionalDefSchemaId() );

		CFBamRelationByDefSchemaIdxKey newKeyDefSchemaIdx = schema.getFactoryRelation().newDefSchemaIdxKey();
		newKeyDefSchemaIdx.setOptionalDefSchemaTenantId( Buff.getOptionalDefSchemaTenantId() );
		newKeyDefSchemaIdx.setOptionalDefSchemaId( Buff.getOptionalDefSchemaId() );

		CFBamRelationByFromKeyIdxKey existingKeyFromKeyIdx = schema.getFactoryRelation().newFromKeyIdxKey();
		existingKeyFromKeyIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeyFromKeyIdx.setRequiredFromIndexId( existing.getRequiredFromIndexId() );

		CFBamRelationByFromKeyIdxKey newKeyFromKeyIdx = schema.getFactoryRelation().newFromKeyIdxKey();
		newKeyFromKeyIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeyFromKeyIdx.setRequiredFromIndexId( Buff.getRequiredFromIndexId() );

		CFBamRelationByToTblIdxKey existingKeyToTblIdx = schema.getFactoryRelation().newToTblIdxKey();
		existingKeyToTblIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeyToTblIdx.setRequiredToTableId( existing.getRequiredToTableId() );

		CFBamRelationByToTblIdxKey newKeyToTblIdx = schema.getFactoryRelation().newToTblIdxKey();
		newKeyToTblIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeyToTblIdx.setRequiredToTableId( Buff.getRequiredToTableId() );

		CFBamRelationByToKeyIdxKey existingKeyToKeyIdx = schema.getFactoryRelation().newToKeyIdxKey();
		existingKeyToKeyIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeyToKeyIdx.setRequiredToIndexId( existing.getRequiredToIndexId() );

		CFBamRelationByToKeyIdxKey newKeyToKeyIdx = schema.getFactoryRelation().newToKeyIdxKey();
		newKeyToKeyIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeyToKeyIdx.setRequiredToIndexId( Buff.getRequiredToIndexId() );

		CFBamRelationByNarrowedIdxKey existingKeyNarrowedIdx = schema.getFactoryRelation().newNarrowedIdxKey();
		existingKeyNarrowedIdx.setOptionalNarrowedTenantId( existing.getOptionalNarrowedTenantId() );
		existingKeyNarrowedIdx.setOptionalNarrowedId( existing.getOptionalNarrowedId() );

		CFBamRelationByNarrowedIdxKey newKeyNarrowedIdx = schema.getFactoryRelation().newNarrowedIdxKey();
		newKeyNarrowedIdx.setOptionalNarrowedTenantId( Buff.getOptionalNarrowedTenantId() );
		newKeyNarrowedIdx.setOptionalNarrowedId( Buff.getOptionalNarrowedId() );

		// Check unique indexes

		if( ! existingKeyUNameIdx.equals( newKeyUNameIdx ) ) {
			if( dictByUNameIdx.containsKey( newKeyUNameIdx ) ) {
				throw new CFLibUniqueIndexViolationException( getClass(),
					"updateRelation",
					"RelationUNameIdx",
					newKeyUNameIdx );
			}
		}

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableScope().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						"updateRelation",
						"Superclass",
						"SuperClass",
						"Scope",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableTable().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredTableId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						"updateRelation",
						"Container",
						"FromTable",
						"Table",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableTenant().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						"updateRelation",
						"Owner",
						"RelTenant",
						"Tenant",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableIndex().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredFromIndexId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						"updateRelation",
						"Lookup",
						"FromIndex",
						"Index",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableTable().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredToTableId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						"updateRelation",
						"Lookup",
						"ToTable",
						"Table",
						null );
				}
			}
		}

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableIndex().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredToIndexId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						"updateRelation",
						"Lookup",
						"ToIndex",
						"Index",
						null );
				}
			}
		}

		// Update is valid

		Map< CFBamScopePKey, CFBamRelationBuff > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		dictByUNameIdx.remove( existingKeyUNameIdx );
		dictByUNameIdx.put( newKeyUNameIdx, Buff );

		subdict = dictByRelnTenantIdx.get( existingKeyRelnTenantIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByRelnTenantIdx.containsKey( newKeyRelnTenantIdx ) ) {
			subdict = dictByRelnTenantIdx.get( newKeyRelnTenantIdx );
		}
		else {
			subdict = new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByRelnTenantIdx.put( newKeyRelnTenantIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByRelTableIdx.get( existingKeyRelTableIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByRelTableIdx.containsKey( newKeyRelTableIdx ) ) {
			subdict = dictByRelTableIdx.get( newKeyRelTableIdx );
		}
		else {
			subdict = new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByRelTableIdx.put( newKeyRelTableIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByCodeVisIdx.get( existingKeyCodeVisIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByCodeVisIdx.containsKey( newKeyCodeVisIdx ) ) {
			subdict = dictByCodeVisIdx.get( newKeyCodeVisIdx );
		}
		else {
			subdict = new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByCodeVisIdx.put( newKeyCodeVisIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByTableCodeVisIdx.get( existingKeyTableCodeVisIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByTableCodeVisIdx.containsKey( newKeyTableCodeVisIdx ) ) {
			subdict = dictByTableCodeVisIdx.get( newKeyTableCodeVisIdx );
		}
		else {
			subdict = new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByTableCodeVisIdx.put( newKeyTableCodeVisIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByDefSchemaIdx.get( existingKeyDefSchemaIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByDefSchemaIdx.containsKey( newKeyDefSchemaIdx ) ) {
			subdict = dictByDefSchemaIdx.get( newKeyDefSchemaIdx );
		}
		else {
			subdict = new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByDefSchemaIdx.put( newKeyDefSchemaIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByFromKeyIdx.get( existingKeyFromKeyIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByFromKeyIdx.containsKey( newKeyFromKeyIdx ) ) {
			subdict = dictByFromKeyIdx.get( newKeyFromKeyIdx );
		}
		else {
			subdict = new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByFromKeyIdx.put( newKeyFromKeyIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByToTblIdx.get( existingKeyToTblIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByToTblIdx.containsKey( newKeyToTblIdx ) ) {
			subdict = dictByToTblIdx.get( newKeyToTblIdx );
		}
		else {
			subdict = new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByToTblIdx.put( newKeyToTblIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByToKeyIdx.get( existingKeyToKeyIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByToKeyIdx.containsKey( newKeyToKeyIdx ) ) {
			subdict = dictByToKeyIdx.get( newKeyToKeyIdx );
		}
		else {
			subdict = new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByToKeyIdx.put( newKeyToKeyIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByNarrowedIdx.get( existingKeyNarrowedIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByNarrowedIdx.containsKey( newKeyNarrowedIdx ) ) {
			subdict = dictByNarrowedIdx.get( newKeyNarrowedIdx );
		}
		else {
			subdict = new HashMap< CFBamScopePKey, CFBamRelationBuff >();
			dictByNarrowedIdx.put( newKeyNarrowedIdx, subdict );
		}
		subdict.put( pkey, Buff );

	}

	public void deleteRelation( CFSecAuthorization Authorization,
		CFBamRelationBuff Buff )
	{
		final String S_ProcName = "CFBamRamRelationTable.deleteRelation() ";
		String classCode;
		CFBamScopePKey pkey = schema.getFactoryScope().newPKey();
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredId( Buff.getRequiredId() );
		CFBamRelationBuff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFLibCollisionDetectedException( getClass(),
				"deleteRelation",
				pkey );
		}
					schema.getTablePopTopDep().deletePopTopDepByContRelIdx( Authorization,
						existing.getRequiredTenantId(),
						existing.getRequiredId() );
					schema.getTableRelationCol().deleteRelationColByRelationIdx( Authorization,
						existing.getRequiredTenantId(),
						existing.getRequiredId() );
		CFBamRelationByUNameIdxKey keyUNameIdx = schema.getFactoryRelation().newUNameIdxKey();
		keyUNameIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyUNameIdx.setRequiredTableId( existing.getRequiredTableId() );
		keyUNameIdx.setRequiredName( existing.getRequiredName() );

		CFBamRelationByRelnTenantIdxKey keyRelnTenantIdx = schema.getFactoryRelation().newRelnTenantIdxKey();
		keyRelnTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		CFBamRelationByRelTableIdxKey keyRelTableIdx = schema.getFactoryRelation().newRelTableIdxKey();
		keyRelTableIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyRelTableIdx.setRequiredTableId( existing.getRequiredTableId() );

		CFBamRelationByCodeVisIdxKey keyCodeVisIdx = schema.getFactoryRelation().newCodeVisIdxKey();
		keyCodeVisIdx.setRequiredCodeVis( existing.getRequiredCodeVis() );

		CFBamRelationByTableCodeVisIdxKey keyTableCodeVisIdx = schema.getFactoryRelation().newTableCodeVisIdxKey();
		keyTableCodeVisIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyTableCodeVisIdx.setRequiredTableId( existing.getRequiredTableId() );
		keyTableCodeVisIdx.setRequiredCodeVis( existing.getRequiredCodeVis() );

		CFBamRelationByDefSchemaIdxKey keyDefSchemaIdx = schema.getFactoryRelation().newDefSchemaIdxKey();
		keyDefSchemaIdx.setOptionalDefSchemaTenantId( existing.getOptionalDefSchemaTenantId() );
		keyDefSchemaIdx.setOptionalDefSchemaId( existing.getOptionalDefSchemaId() );

		CFBamRelationByFromKeyIdxKey keyFromKeyIdx = schema.getFactoryRelation().newFromKeyIdxKey();
		keyFromKeyIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyFromKeyIdx.setRequiredFromIndexId( existing.getRequiredFromIndexId() );

		CFBamRelationByToTblIdxKey keyToTblIdx = schema.getFactoryRelation().newToTblIdxKey();
		keyToTblIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyToTblIdx.setRequiredToTableId( existing.getRequiredToTableId() );

		CFBamRelationByToKeyIdxKey keyToKeyIdx = schema.getFactoryRelation().newToKeyIdxKey();
		keyToKeyIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyToKeyIdx.setRequiredToIndexId( existing.getRequiredToIndexId() );

		CFBamRelationByNarrowedIdxKey keyNarrowedIdx = schema.getFactoryRelation().newNarrowedIdxKey();
		keyNarrowedIdx.setOptionalNarrowedTenantId( existing.getOptionalNarrowedTenantId() );
		keyNarrowedIdx.setOptionalNarrowedId( existing.getOptionalNarrowedId() );

		// Validate reverse foreign keys

		if( schema.getTableChain().readDerivedByPrevRelIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredId() ).length > 0 )
		{
			throw new CFLibDependentsDetectedException( getClass(),
				"deleteRelation",
				"Lookup",
				"PrevRelation",
				"Chain",
				pkey );
		}

		if( schema.getTableChain().readDerivedByNextRelIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredId() ).length > 0 )
		{
			throw new CFLibDependentsDetectedException( getClass(),
				"deleteRelation",
				"Lookup",
				"NextRelation",
				"Chain",
				pkey );
		}

		if( schema.getTableClearDep().readDerivedByClearDepIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredId() ).length > 0 )
		{
			throw new CFLibDependentsDetectedException( getClass(),
				"deleteRelation",
				"Lookup",
				"Relation",
				"ClearDep",
				pkey );
		}

		if( schema.getTableDelDep().readDerivedByDelDepIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredId() ).length > 0 )
		{
			throw new CFLibDependentsDetectedException( getClass(),
				"deleteRelation",
				"Lookup",
				"Relation",
				"DelDep",
				pkey );
		}

		if( schema.getTablePopDep().readDerivedByRelationIdx( Authorization,
					existing.getRequiredTenantId(),
					existing.getRequiredId() ).length > 0 )
		{
			throw new CFLibDependentsDetectedException( getClass(),
				"deleteRelation",
				"Lookup",
				"Relation",
				"PopDep",
				pkey );
		}

		// Delete is valid
		Map< CFBamScopePKey, CFBamRelationBuff > subdict;

		dictByPKey.remove( pkey );

		dictByUNameIdx.remove( keyUNameIdx );

		subdict = dictByRelnTenantIdx.get( keyRelnTenantIdx );
		subdict.remove( pkey );

		subdict = dictByRelTableIdx.get( keyRelTableIdx );
		subdict.remove( pkey );

		subdict = dictByCodeVisIdx.get( keyCodeVisIdx );
		subdict.remove( pkey );

		subdict = dictByTableCodeVisIdx.get( keyTableCodeVisIdx );
		subdict.remove( pkey );

		subdict = dictByDefSchemaIdx.get( keyDefSchemaIdx );
		subdict.remove( pkey );

		subdict = dictByFromKeyIdx.get( keyFromKeyIdx );
		subdict.remove( pkey );

		subdict = dictByToTblIdx.get( keyToTblIdx );
		subdict.remove( pkey );

		subdict = dictByToKeyIdx.get( keyToKeyIdx );
		subdict.remove( pkey );

		subdict = dictByNarrowedIdx.get( keyNarrowedIdx );
		subdict.remove( pkey );

		schema.getTableScope().deleteScope( Authorization,
			Buff );
	}
	public void deleteRelationByUNameIdx( CFSecAuthorization Authorization,
		long argTenantId,
		long argTableId,
		String argName )
	{
		CFBamRelationByUNameIdxKey key = schema.getFactoryRelation().newUNameIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredTableId( argTableId );
		key.setRequiredName( argName );
		deleteRelationByUNameIdx( Authorization, key );
	}

	public void deleteRelationByUNameIdx( CFSecAuthorization Authorization,
		CFBamRelationByUNameIdxKey argKey )
	{
		CFBamRelationBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFBamRelationBuff> matchSet = new LinkedList<CFBamRelationBuff>();
		Iterator<CFBamRelationBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamRelationBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableRelation().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteRelation( Authorization, cur );
		}
	}

	public void deleteRelationByRelnTenantIdx( CFSecAuthorization Authorization,
		long argTenantId )
	{
		CFBamRelationByRelnTenantIdxKey key = schema.getFactoryRelation().newRelnTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteRelationByRelnTenantIdx( Authorization, key );
	}

	public void deleteRelationByRelnTenantIdx( CFSecAuthorization Authorization,
		CFBamRelationByRelnTenantIdxKey argKey )
	{
		CFBamRelationBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFBamRelationBuff> matchSet = new LinkedList<CFBamRelationBuff>();
		Iterator<CFBamRelationBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamRelationBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableRelation().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteRelation( Authorization, cur );
		}
	}

	public void deleteRelationByRelTableIdx( CFSecAuthorization Authorization,
		long argTenantId,
		long argTableId )
	{
		CFBamRelationByRelTableIdxKey key = schema.getFactoryRelation().newRelTableIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredTableId( argTableId );
		deleteRelationByRelTableIdx( Authorization, key );
	}

	public void deleteRelationByRelTableIdx( CFSecAuthorization Authorization,
		CFBamRelationByRelTableIdxKey argKey )
	{
		CFBamRelationBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFBamRelationBuff> matchSet = new LinkedList<CFBamRelationBuff>();
		Iterator<CFBamRelationBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamRelationBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableRelation().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteRelation( Authorization, cur );
		}
	}

	public void deleteRelationByCodeVisIdx( CFSecAuthorization Authorization,
		ICFBamSchema.CodeVisibilityEnum argCodeVis )
	{
		CFBamRelationByCodeVisIdxKey key = schema.getFactoryRelation().newCodeVisIdxKey();
		key.setRequiredCodeVis( argCodeVis );
		deleteRelationByCodeVisIdx( Authorization, key );
	}

	public void deleteRelationByCodeVisIdx( CFSecAuthorization Authorization,
		CFBamRelationByCodeVisIdxKey argKey )
	{
		CFBamRelationBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFBamRelationBuff> matchSet = new LinkedList<CFBamRelationBuff>();
		Iterator<CFBamRelationBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamRelationBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableRelation().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteRelation( Authorization, cur );
		}
	}

	public void deleteRelationByTableCodeVisIdx( CFSecAuthorization Authorization,
		long argTenantId,
		long argTableId,
		ICFBamSchema.CodeVisibilityEnum argCodeVis )
	{
		CFBamRelationByTableCodeVisIdxKey key = schema.getFactoryRelation().newTableCodeVisIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredTableId( argTableId );
		key.setRequiredCodeVis( argCodeVis );
		deleteRelationByTableCodeVisIdx( Authorization, key );
	}

	public void deleteRelationByTableCodeVisIdx( CFSecAuthorization Authorization,
		CFBamRelationByTableCodeVisIdxKey argKey )
	{
		CFBamRelationBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFBamRelationBuff> matchSet = new LinkedList<CFBamRelationBuff>();
		Iterator<CFBamRelationBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamRelationBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableRelation().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteRelation( Authorization, cur );
		}
	}

	public void deleteRelationByDefSchemaIdx( CFSecAuthorization Authorization,
		Long argDefSchemaTenantId,
		Long argDefSchemaId )
	{
		CFBamRelationByDefSchemaIdxKey key = schema.getFactoryRelation().newDefSchemaIdxKey();
		key.setOptionalDefSchemaTenantId( argDefSchemaTenantId );
		key.setOptionalDefSchemaId( argDefSchemaId );
		deleteRelationByDefSchemaIdx( Authorization, key );
	}

	public void deleteRelationByDefSchemaIdx( CFSecAuthorization Authorization,
		CFBamRelationByDefSchemaIdxKey argKey )
	{
		CFBamRelationBuff cur;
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
		LinkedList<CFBamRelationBuff> matchSet = new LinkedList<CFBamRelationBuff>();
		Iterator<CFBamRelationBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamRelationBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableRelation().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteRelation( Authorization, cur );
		}
	}

	public void deleteRelationByFromKeyIdx( CFSecAuthorization Authorization,
		long argTenantId,
		long argFromIndexId )
	{
		CFBamRelationByFromKeyIdxKey key = schema.getFactoryRelation().newFromKeyIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredFromIndexId( argFromIndexId );
		deleteRelationByFromKeyIdx( Authorization, key );
	}

	public void deleteRelationByFromKeyIdx( CFSecAuthorization Authorization,
		CFBamRelationByFromKeyIdxKey argKey )
	{
		CFBamRelationBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFBamRelationBuff> matchSet = new LinkedList<CFBamRelationBuff>();
		Iterator<CFBamRelationBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamRelationBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableRelation().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteRelation( Authorization, cur );
		}
	}

	public void deleteRelationByToTblIdx( CFSecAuthorization Authorization,
		long argTenantId,
		long argToTableId )
	{
		CFBamRelationByToTblIdxKey key = schema.getFactoryRelation().newToTblIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredToTableId( argToTableId );
		deleteRelationByToTblIdx( Authorization, key );
	}

	public void deleteRelationByToTblIdx( CFSecAuthorization Authorization,
		CFBamRelationByToTblIdxKey argKey )
	{
		CFBamRelationBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFBamRelationBuff> matchSet = new LinkedList<CFBamRelationBuff>();
		Iterator<CFBamRelationBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamRelationBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableRelation().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteRelation( Authorization, cur );
		}
	}

	public void deleteRelationByToKeyIdx( CFSecAuthorization Authorization,
		long argTenantId,
		long argToIndexId )
	{
		CFBamRelationByToKeyIdxKey key = schema.getFactoryRelation().newToKeyIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredToIndexId( argToIndexId );
		deleteRelationByToKeyIdx( Authorization, key );
	}

	public void deleteRelationByToKeyIdx( CFSecAuthorization Authorization,
		CFBamRelationByToKeyIdxKey argKey )
	{
		CFBamRelationBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFBamRelationBuff> matchSet = new LinkedList<CFBamRelationBuff>();
		Iterator<CFBamRelationBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamRelationBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableRelation().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteRelation( Authorization, cur );
		}
	}

	public void deleteRelationByNarrowedIdx( CFSecAuthorization Authorization,
		Long argNarrowedTenantId,
		Long argNarrowedId )
	{
		CFBamRelationByNarrowedIdxKey key = schema.getFactoryRelation().newNarrowedIdxKey();
		key.setOptionalNarrowedTenantId( argNarrowedTenantId );
		key.setOptionalNarrowedId( argNarrowedId );
		deleteRelationByNarrowedIdx( Authorization, key );
	}

	public void deleteRelationByNarrowedIdx( CFSecAuthorization Authorization,
		CFBamRelationByNarrowedIdxKey argKey )
	{
		CFBamRelationBuff cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalNarrowedTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalNarrowedId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFBamRelationBuff> matchSet = new LinkedList<CFBamRelationBuff>();
		Iterator<CFBamRelationBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamRelationBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableRelation().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteRelation( Authorization, cur );
		}
	}

	public void deleteRelationByIdIdx( CFSecAuthorization Authorization,
		long argTenantId,
		long argId )
	{
		CFBamScopePKey key = schema.getFactoryScope().newPKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredId( argId );
		deleteRelationByIdIdx( Authorization, key );
	}

	public void deleteRelationByIdIdx( CFSecAuthorization Authorization,
		CFBamScopePKey argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		CFBamRelationBuff cur;
		LinkedList<CFBamRelationBuff> matchSet = new LinkedList<CFBamRelationBuff>();
		Iterator<CFBamRelationBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamRelationBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableRelation().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteRelation( Authorization, cur );
		}
	}

	public void deleteRelationByTenantIdx( CFSecAuthorization Authorization,
		long argTenantId )
	{
		CFBamScopeByTenantIdxKey key = schema.getFactoryScope().newTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteRelationByTenantIdx( Authorization, key );
	}

	public void deleteRelationByTenantIdx( CFSecAuthorization Authorization,
		CFBamScopeByTenantIdxKey argKey )
	{
		CFBamRelationBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFBamRelationBuff> matchSet = new LinkedList<CFBamRelationBuff>();
		Iterator<CFBamRelationBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFBamRelationBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableRelation().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() );
			deleteRelation( Authorization, cur );
		}
	}

	public void releasePreparedStatements() {
	}
}

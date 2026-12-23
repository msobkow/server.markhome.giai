/*
 *	server.markhome.giai.v1_1.ycf.v2_13.cfcore - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 2.13 Code Fractal Core
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mail:mark.sobkow@gmail.com)
 *
 *	LICENSE INFORMATION
 *
 *	The GiAI 1.1 Yorkton Code Fractal 2.13 Code Fractal Core source code components are Licensed under the GiAI Ethical General Public License, Version 1.1 or later,
 *	or under a GiAI Ethical Commercial License, Version 1.1 or later (see samples for details about what capabilties each Commercial License grants.) To purchase GiAI 1.1 Ethical Commercial
 *	Licenses, contact Mark Stephen Sobkow at mail:mark.sobkow@gmail.com and negotiate terms to cover your legal requirements for your product and tool development plans, arrange payment
 *	using Canadian legal currency transfer facilities, and receive your customized Commercial License granting permission to extend, enhance, and possibly modify the licensed code.  The
 *	specific terms of the Commercial License grants are negotiated on a per-client basis.
 *
 *	GiAI 1.1 Yorkton Code Fractal 2.13 Code Fractal Core is an "ethical" projects because all of the source code requires that users, developers, integrators, or distributors of any kind that
 *	rely on this code base are required to comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme Court of Canada, usually through Canadian
 *	Charter of Rights cases.  The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court interpretations, it provides solid guarantees
 *	of mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the right to make political and religious choices as you see fit, and to
 *	expect to be treated with a modicum of courtesy in public.  These rights don't just apply to Canadian Citizens, but to anybody who is in Canada that is a Human Being regardless of race,
 *	creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme Court of Canada rulings is that the GiAI Ethical licenses DO NOT recognize the use of the "Notwithstanding
 *	Clause" of the Canadian Constitution to override the HUMAN RIGHTS guaranteed by the Canadian Charter of Rights. Human Rights are endemic to being a human being and may NOT be overridden nor
 *	taken away at the stroke of a pen by any level of government in Canada or elsewhere.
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

package server.markhome.giai.v1_1.ycf.v2_13.cfcore;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binary.Base64;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.xml.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfcore.cfgenkb.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfcore.cfgenkbobj.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfcore.cfgenkbobj.*;

/*
 *	CFGenKbRamGelCacheTable in-memory RAM DbIO implementation
 *	for GelCache.
 */
public class CFGenKbRamGelCacheTable
	implements ICFGenKbGelCacheTable
{
	private ICFGenKbSchema schema;
	private Map< CFGenKbGelCachePKey,
				CFGenKbGelCacheBuff > dictByPKey
		= new HashMap< CFGenKbGelCachePKey,
				CFGenKbGelCacheBuff >();
	private Map< CFGenKbGelCacheByTenantIdxKey,
				Map< CFGenKbGelCachePKey,
					CFGenKbGelCacheBuff >> dictByTenantIdx
		= new HashMap< CFGenKbGelCacheByTenantIdxKey,
				Map< CFGenKbGelCachePKey,
					CFGenKbGelCacheBuff >>();
	private Map< CFGenKbGelCacheByAltIdxKey,
			CFGenKbGelCacheBuff > dictByAltIdx
		= new HashMap< CFGenKbGelCacheByAltIdxKey,
			CFGenKbGelCacheBuff >();

	public CFGenKbRamGelCacheTable( ICFGenKbSchema argSchema ) {
		schema = argSchema;
	}

	public void createGelCache( CFGenKbAuthorization Authorization,
		CFGenKbGelCacheBuff Buff )
	{
		final String S_ProcName = "createGelCache";
		CFGenKbGelCachePKey pkey = schema.getFactoryGelCache().newPKey();
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredGelCacheId( ((CFGenKbRamTenantTable)schema.getTableTenant()).nextGelCacheIdGen( Authorization,
			Buff.getRequiredTenantId() ) );
		Buff.setRequiredTenantId( pkey.getRequiredTenantId() );
		Buff.setRequiredGelCacheId( pkey.getRequiredGelCacheId() );
		CFGenKbGelCacheByTenantIdxKey keyTenantIdx = schema.getFactoryGelCache().newTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		CFGenKbGelCacheByAltIdxKey keyAltIdx = schema.getFactoryGelCache().newAltIdxKey();
		keyAltIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keyAltIdx.setRequiredCacheName( Buff.getRequiredCacheName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFLibPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByAltIdx.containsKey( keyAltIdx ) ) {
			throw new CFLibUniqueIndexViolationException( getClass(),
				S_ProcName,
				"GelCacheAltIdIdx",
				keyAltIdx );
		}

		// Validate foreign keys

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
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< CFGenKbGelCachePKey, CFGenKbGelCacheBuff > subdictTenantIdx;
		if( dictByTenantIdx.containsKey( keyTenantIdx ) ) {
			subdictTenantIdx = dictByTenantIdx.get( keyTenantIdx );
		}
		else {
			subdictTenantIdx = new HashMap< CFGenKbGelCachePKey, CFGenKbGelCacheBuff >();
			dictByTenantIdx.put( keyTenantIdx, subdictTenantIdx );
		}
		subdictTenantIdx.put( pkey, Buff );

		dictByAltIdx.put( keyAltIdx, Buff );

	}

	public CFGenKbGelCacheBuff readDerived( CFGenKbAuthorization Authorization,
		CFGenKbGelCachePKey PKey )
	{
		final String S_ProcName = "CFGenKbRamGelCache.readDerived";
		CFGenKbGelCachePKey key = schema.getFactoryGelCache().newPKey();
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		CFGenKbGelCacheBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbGelCacheBuff lockDerived( CFGenKbAuthorization Authorization,
		CFGenKbGelCachePKey PKey )
	{
		final String S_ProcName = "CFGenKbRamGelCache.readDerived";
		CFGenKbGelCachePKey key = schema.getFactoryGelCache().newPKey();
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		CFGenKbGelCacheBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbGelCacheBuff[] readAllDerived( CFGenKbAuthorization Authorization ) {
		final String S_ProcName = "CFGenKbRamGelCache.readAllDerived";
		CFGenKbGelCacheBuff[] retList = new CFGenKbGelCacheBuff[ dictByPKey.values().size() ];
		Iterator< CFGenKbGelCacheBuff > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	public CFGenKbGelCacheBuff[] readDerivedByTenantIdx( CFGenKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "CFGenKbRamGelCache.readDerivedByTenantIdx";
		CFGenKbGelCacheByTenantIdxKey key = schema.getFactoryGelCache().newTenantIdxKey();
		key.setRequiredTenantId( TenantId );

		CFGenKbGelCacheBuff[] recArray;
		if( dictByTenantIdx.containsKey( key ) ) {
			Map< CFGenKbGelCachePKey, CFGenKbGelCacheBuff > subdictTenantIdx
				= dictByTenantIdx.get( key );
			recArray = new CFGenKbGelCacheBuff[ subdictTenantIdx.size() ];
			Iterator< CFGenKbGelCacheBuff > iter = subdictTenantIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< CFGenKbGelCachePKey, CFGenKbGelCacheBuff > subdictTenantIdx
				= new HashMap< CFGenKbGelCachePKey, CFGenKbGelCacheBuff >();
			dictByTenantIdx.put( key, subdictTenantIdx );
			recArray = new CFGenKbGelCacheBuff[0];
		}
		return( recArray );
	}

	public CFGenKbGelCacheBuff readDerivedByAltIdx( CFGenKbAuthorization Authorization,
		long TenantId,
		String CacheName )
	{
		final String S_ProcName = "CFGenKbRamGelCache.readDerivedByAltIdx";
		CFGenKbGelCacheByAltIdxKey key = schema.getFactoryGelCache().newAltIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredCacheName( CacheName );

		CFGenKbGelCacheBuff buff;
		if( dictByAltIdx.containsKey( key ) ) {
			buff = dictByAltIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbGelCacheBuff readDerivedByIdIdx( CFGenKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "CFGenKbRamGelCache.readDerivedByIdIdx() ";
		CFGenKbGelCachePKey key = schema.getFactoryGelCache().newPKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );

		CFGenKbGelCacheBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbGelCacheBuff readBuff( CFGenKbAuthorization Authorization,
		CFGenKbGelCachePKey PKey )
	{
		final String S_ProcName = "CFGenKbRamGelCache.readBuff";
		CFGenKbGelCacheBuff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a915" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbGelCacheBuff lockBuff( CFGenKbAuthorization Authorization,
		CFGenKbGelCachePKey PKey )
	{
		final String S_ProcName = "lockBuff";
		CFGenKbGelCacheBuff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a915" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbGelCacheBuff[] readAllBuff( CFGenKbAuthorization Authorization )
	{
		final String S_ProcName = "CFGenKbRamGelCache.readAllBuff";
		CFGenKbGelCacheBuff buff;
		ArrayList<CFGenKbGelCacheBuff> filteredList = new ArrayList<CFGenKbGelCacheBuff>();
		CFGenKbGelCacheBuff[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a915" ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new CFGenKbGelCacheBuff[0] ) );
	}

	public CFGenKbGelCacheBuff readBuffByIdIdx( CFGenKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "CFGenKbRamGelCache.readBuffByIdIdx() ";
		CFGenKbGelCacheBuff buff = readDerivedByIdIdx( Authorization,
			TenantId,
			GelCacheId );
		if( ( buff != null ) && buff.getClassCode().equals( "a915" ) ) {
			return( (CFGenKbGelCacheBuff)buff );
		}
		else {
			return( null );
		}
	}

	public CFGenKbGelCacheBuff[] readBuffByTenantIdx( CFGenKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "CFGenKbRamGelCache.readBuffByTenantIdx() ";
		CFGenKbGelCacheBuff buff;
		ArrayList<CFGenKbGelCacheBuff> filteredList = new ArrayList<CFGenKbGelCacheBuff>();
		CFGenKbGelCacheBuff[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a915" ) ) {
				filteredList.add( (CFGenKbGelCacheBuff)buff );
			}
		}
		return( filteredList.toArray( new CFGenKbGelCacheBuff[0] ) );
	}

	public CFGenKbGelCacheBuff readBuffByAltIdx( CFGenKbAuthorization Authorization,
		long TenantId,
		String CacheName )
	{
		final String S_ProcName = "CFGenKbRamGelCache.readBuffByAltIdx() ";
		CFGenKbGelCacheBuff buff = readDerivedByAltIdx( Authorization,
			TenantId,
			CacheName );
		if( ( buff != null ) && buff.getClassCode().equals( "a915" ) ) {
			return( (CFGenKbGelCacheBuff)buff );
		}
		else {
			return( null );
		}
	}

	public void updateGelCache( CFGenKbAuthorization Authorization,
		CFGenKbGelCacheBuff Buff )
	{
		CFGenKbGelCachePKey pkey = schema.getFactoryGelCache().newPKey();
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredGelCacheId( Buff.getRequiredGelCacheId() );
		CFGenKbGelCacheBuff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFLibStaleCacheDetectedException( getClass(),
				"updateGelCache",
				"Existing record not found",
				"GelCache",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFLibCollisionDetectedException( getClass(),
				"updateGelCache",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		CFGenKbGelCacheByTenantIdxKey existingKeyTenantIdx = schema.getFactoryGelCache().newTenantIdxKey();
		existingKeyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		CFGenKbGelCacheByTenantIdxKey newKeyTenantIdx = schema.getFactoryGelCache().newTenantIdxKey();
		newKeyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		CFGenKbGelCacheByAltIdxKey existingKeyAltIdx = schema.getFactoryGelCache().newAltIdxKey();
		existingKeyAltIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeyAltIdx.setRequiredCacheName( existing.getRequiredCacheName() );

		CFGenKbGelCacheByAltIdxKey newKeyAltIdx = schema.getFactoryGelCache().newAltIdxKey();
		newKeyAltIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeyAltIdx.setRequiredCacheName( Buff.getRequiredCacheName() );

		// Check unique indexes

		if( ! existingKeyAltIdx.equals( newKeyAltIdx ) ) {
			if( dictByAltIdx.containsKey( newKeyAltIdx ) ) {
				throw new CFLibUniqueIndexViolationException( getClass(),
					"updateGelCache",
					"GelCacheAltIdIdx",
					newKeyAltIdx );
			}
		}

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableTenant().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						"updateGelCache",
						"Owner",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		// Update is valid

		Map< CFGenKbGelCachePKey, CFGenKbGelCacheBuff > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByTenantIdx.get( existingKeyTenantIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByTenantIdx.containsKey( newKeyTenantIdx ) ) {
			subdict = dictByTenantIdx.get( newKeyTenantIdx );
		}
		else {
			subdict = new HashMap< CFGenKbGelCachePKey, CFGenKbGelCacheBuff >();
			dictByTenantIdx.put( newKeyTenantIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByAltIdx.remove( existingKeyAltIdx );
		dictByAltIdx.put( newKeyAltIdx, Buff );

	}

	public void deleteGelCache( CFGenKbAuthorization Authorization,
		CFGenKbGelCacheBuff Buff )
	{
		final String S_ProcName = "CFGenKbRamGelCacheTable.deleteGelCache() ";
		String classCode;
		CFGenKbGelCachePKey pkey = schema.getFactoryGelCache().newPKey();
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredGelCacheId( Buff.getRequiredGelCacheId() );
		CFGenKbGelCacheBuff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFLibCollisionDetectedException( getClass(),
				"deleteGelCache",
				pkey );
		}
		CFGenKbGelCacheByTenantIdxKey keyTenantIdx = schema.getFactoryGelCache().newTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		CFGenKbGelCacheByAltIdxKey keyAltIdx = schema.getFactoryGelCache().newAltIdxKey();
		keyAltIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyAltIdx.setRequiredCacheName( existing.getRequiredCacheName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< CFGenKbGelCachePKey, CFGenKbGelCacheBuff > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByTenantIdx.get( keyTenantIdx );
		subdict.remove( pkey );

		dictByAltIdx.remove( keyAltIdx );

	}
	public void deleteGelCacheByIdIdx( CFGenKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		CFGenKbGelCachePKey key = schema.getFactoryGelCache().newPKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredGelCacheId( argGelCacheId );
		deleteGelCacheByIdIdx( Authorization, key );
	}

	public void deleteGelCacheByIdIdx( CFGenKbAuthorization Authorization,
		CFGenKbGelCachePKey argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		CFGenKbGelCacheBuff cur;
		LinkedList<CFGenKbGelCacheBuff> matchSet = new LinkedList<CFGenKbGelCacheBuff>();
		Iterator<CFGenKbGelCacheBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbGelCacheBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableGelCache().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId() );
			deleteGelCache( Authorization, cur );
		}
	}

	public void deleteGelCacheByTenantIdx( CFGenKbAuthorization Authorization,
		long argTenantId )
	{
		CFGenKbGelCacheByTenantIdxKey key = schema.getFactoryGelCache().newTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteGelCacheByTenantIdx( Authorization, key );
	}

	public void deleteGelCacheByTenantIdx( CFGenKbAuthorization Authorization,
		CFGenKbGelCacheByTenantIdxKey argKey )
	{
		CFGenKbGelCacheBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbGelCacheBuff> matchSet = new LinkedList<CFGenKbGelCacheBuff>();
		Iterator<CFGenKbGelCacheBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbGelCacheBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableGelCache().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId() );
			deleteGelCache( Authorization, cur );
		}
	}

	public void deleteGelCacheByAltIdx( CFGenKbAuthorization Authorization,
		long argTenantId,
		String argCacheName )
	{
		CFGenKbGelCacheByAltIdxKey key = schema.getFactoryGelCache().newAltIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredCacheName( argCacheName );
		deleteGelCacheByAltIdx( Authorization, key );
	}

	public void deleteGelCacheByAltIdx( CFGenKbAuthorization Authorization,
		CFGenKbGelCacheByAltIdxKey argKey )
	{
		CFGenKbGelCacheBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbGelCacheBuff> matchSet = new LinkedList<CFGenKbGelCacheBuff>();
		Iterator<CFGenKbGelCacheBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbGelCacheBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableGelCache().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId() );
			deleteGelCache( Authorization, cur );
		}
	}

	public void releasePreparedStatements() {
	}
}

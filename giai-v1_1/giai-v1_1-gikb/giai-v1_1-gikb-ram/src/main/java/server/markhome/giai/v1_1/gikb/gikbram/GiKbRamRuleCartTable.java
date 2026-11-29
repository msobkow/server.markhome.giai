
// Description: Java 25 in-memory RAM DbIO implementation for RuleCart.

/*
 *	server.markhome.giai.GiKb
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.gikb - Guided Intelligence Architecture Implementation v1.1.42 GiKB - Guided Intelligence Knowledge Base
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Knowledge Base definition and implementation.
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

package server.markhome.giai.v1_1.gikb.gikbram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.gikb.gikb.*;
import server.markhome.giai.v1_1.gikb.gikb.buff.*;
import server.markhome.giai.v1_1.gikb.gikbobj.*;

/*
 *	GiKbRamRuleCartTable in-memory RAM DbIO implementation
 *	for RuleCart.
 */
public class GiKbRamRuleCartTable
	implements IGiKbRuleCartTable
{
	private IGiKbSchema schema;
	private Map< IGiKbRuleCartPKey,
				GiKbBuffRuleCart > dictByPKey
		= new HashMap< IGiKbRuleCartPKey,
				GiKbBuffRuleCart >();
	private Map< GiKbBuffRuleCartByTenantIdxKey,
				Map< GiKbBuffRuleCartPKey,
					GiKbBuffRuleCart >> dictByTenantIdx
		= new HashMap< GiKbBuffRuleCartByTenantIdxKey,
				Map< GiKbBuffRuleCartPKey,
					GiKbBuffRuleCart >>();
	private Map< GiKbBuffRuleCartByNameIdxKey,
			GiKbBuffRuleCart > dictByNameIdx
		= new HashMap< GiKbBuffRuleCartByNameIdxKey,
			GiKbBuffRuleCart >();

	public GiKbRamRuleCartTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffRuleCart ensureRec(IGiKbRuleCart rec) {
		return (((GiKbBuffRuleCartFactoryService)(schema.getGiKbBuffFactory().getFactoryRuleCart())).ensureRec(rec));
	}

	@Override
	public IGiKbRuleCart createRuleCart( IGiKbAuthorization Authorization,
		IGiKbRuleCart iBuff )
	{
		final String S_ProcName = "createRuleCart";
		
		GiKbBuffRuleCart Buff = (GiKbBuffRuleCart)ensureRec(iBuff);
		GiKbBuffRuleCartPKey pkey = (GiKbBuffRuleCartPKey)(schema.getGiKbBuffFactory().getFactoryRuleCart().newPKey());
		pkey.setRequiredTenantId(Buff.getRequiredTenantId());
		pkey.setRequiredTenantId( Buff.getRequiredTenantId() );
		pkey.setRequiredId( schema.nextRuleCartIdGen() );
		Buff.setRequiredContainerTenant( pkey.getRequiredTenantId() );
		Buff.setRequiredTenantId( pkey.getRequiredTenantId() );
		Buff.setRequiredId( pkey.getRequiredId() );
		GiKbBuffRuleCartByTenantIdxKey keyTenantIdx = (GiKbBuffRuleCartByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryRuleCart().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		GiKbBuffRuleCartByNameIdxKey keyNameIdx = (GiKbBuffRuleCartByNameIdxKey)schema.getGiKbBuffFactory().getFactoryRuleCart().newByNameIdxKey();
		keyNameIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		keyNameIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByNameIdx.containsKey( keyNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"RuleCartName",
				"RuleCartName",
				keyNameIdx );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableTenant().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"Tenant",
						"Tenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< GiKbBuffRuleCartPKey, GiKbBuffRuleCart > subdictTenantIdx;
		if( dictByTenantIdx.containsKey( keyTenantIdx ) ) {
			subdictTenantIdx = dictByTenantIdx.get( keyTenantIdx );
		}
		else {
			subdictTenantIdx = new HashMap< GiKbBuffRuleCartPKey, GiKbBuffRuleCart >();
			dictByTenantIdx.put( keyTenantIdx, subdictTenantIdx );
		}
		subdictTenantIdx.put( pkey, Buff );

		dictByNameIdx.put( keyNameIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbRuleCart.CLASS_CODE) {
				GiKbBuffRuleCart retbuff = ((GiKbBuffRuleCart)(schema.getGiKbBuffFactory().getFactoryRuleCart().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbRuleCart readDerived( IGiKbAuthorization Authorization,
		long TenantId,
		long Id )
	{
		{	$implCommaIJavaOptAtomType$ testTenantId = TenantId;
			if (testTenantId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testId = Id;
			if (testId == null) {
				return( null );
			}
		}
		GiKbBuffRuleCartPKey key = (GiKbBuffRuleCartPKey)(schema.getGiKbBuffFactory().getFactoryRuleCart().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredId( Id );
		return( readDerived( Authorization, key ) );
	}

	public IGiKbRuleCart readDerived( IGiKbAuthorization Authorization,
		IGiKbRuleCartPKey PKey )
	{
		final String S_ProcName = "GiKbRamRuleCart.readDerived";
		GiKbBuffRuleCartPKey key = (GiKbBuffRuleCartPKey)(schema.getGiKbBuffFactory().getFactoryRuleCart().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredId( PKey.getRequiredId() );
		IGiKbRuleCart buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbRuleCart lockDerived( IGiKbAuthorization Authorization,
		IGiKbRuleCartPKey PKey )
	{
		final String S_ProcName = "GiKbRamRuleCart.lockDerived";
		GiKbBuffRuleCartPKey key = (GiKbBuffRuleCartPKey)(schema.getGiKbBuffFactory().getFactoryRuleCart().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredId( PKey.getRequiredId() );
		IGiKbRuleCart buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbRuleCart[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamRuleCart.readAllDerived";
		IGiKbRuleCart[] retList = new IGiKbRuleCart[ dictByPKey.values().size() ];
		Iterator< GiKbBuffRuleCart > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbRuleCart[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamRuleCart.readDerivedByTenantIdx";
		GiKbBuffRuleCartByTenantIdxKey key = (GiKbBuffRuleCartByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryRuleCart().newByTenantIdxKey();

		key.setRequiredTenantId( TenantId );
		IGiKbRuleCart[] recArray;
		if( dictByTenantIdx.containsKey( key ) ) {
			Map< GiKbBuffRuleCartPKey, GiKbBuffRuleCart > subdictTenantIdx
				= dictByTenantIdx.get( key );
			recArray = new IGiKbRuleCart[ subdictTenantIdx.size() ];
			Iterator< GiKbBuffRuleCart > iter = subdictTenantIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffRuleCartPKey, GiKbBuffRuleCart > subdictTenantIdx
				= new HashMap< GiKbBuffRuleCartPKey, GiKbBuffRuleCart >();
			dictByTenantIdx.put( key, subdictTenantIdx );
			recArray = new IGiKbRuleCart[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbRuleCart readDerivedByNameIdx( IGiKbAuthorization Authorization,
		long TenantId,
		String Name )
	{
		final String S_ProcName = "GiKbRamRuleCart.readDerivedByNameIdx";
		GiKbBuffRuleCartByNameIdxKey key = (GiKbBuffRuleCartByNameIdxKey)schema.getGiKbBuffFactory().getFactoryRuleCart().newByNameIdxKey();

		key.setRequiredTenantId( TenantId );
		key.setRequiredName( Name );
		IGiKbRuleCart buff;
		if( dictByNameIdx.containsKey( key ) ) {
			buff = dictByNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbRuleCart readDerivedByIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long Id )
	{
		final String S_ProcName = "GiKbRamRuleCart.readDerivedByIdIdx() ";
		GiKbBuffRuleCartPKey key = (GiKbBuffRuleCartPKey)(schema.getGiKbBuffFactory().getFactoryRuleCart().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredId( Id );
		IGiKbRuleCart buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbRuleCart readRec( IGiKbAuthorization Authorization,
		long TenantId,
		long Id )
	{
		GiKbBuffRuleCartPKey key = (GiKbBuffRuleCartPKey)(schema.getGiKbBuffFactory().getFactoryRuleCart().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredId( Id );
		return( readRec( Authorization, key ) );
	}

	@Override
	public IGiKbRuleCart readRec( IGiKbAuthorization Authorization,
		IGiKbRuleCartPKey PKey )
	{
		final String S_ProcName = "GiKbRamRuleCart.readRec";
		IGiKbRuleCart buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbRuleCart.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbRuleCart lockRec( IGiKbAuthorization Authorization,
		IGiKbRuleCartPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbRuleCart buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbRuleCart.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbRuleCart[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamRuleCart.readAllRec";
		IGiKbRuleCart buff;
		ArrayList<IGiKbRuleCart> filteredList = new ArrayList<IGiKbRuleCart>();
		IGiKbRuleCart[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbRuleCart.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbRuleCart[0] ) );
	}

	@Override
	public IGiKbRuleCart readRecByIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long Id )
	{
		final String S_ProcName = "GiKbRamRuleCart.readRecByIdIdx() ";
		IGiKbRuleCart buff = readDerivedByIdIdx( Authorization,
			TenantId,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbRuleCart.CLASS_CODE ) ) {
			return( (IGiKbRuleCart)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbRuleCart[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamRuleCart.readRecByTenantIdx() ";
		IGiKbRuleCart buff;
		ArrayList<IGiKbRuleCart> filteredList = new ArrayList<IGiKbRuleCart>();
		IGiKbRuleCart[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbRuleCart.CLASS_CODE ) ) {
				filteredList.add( (IGiKbRuleCart)buff );
			}
		}
		return( filteredList.toArray( new IGiKbRuleCart[0] ) );
	}

	@Override
	public IGiKbRuleCart readRecByNameIdx( IGiKbAuthorization Authorization,
		long TenantId,
		String Name )
	{
		final String S_ProcName = "GiKbRamRuleCart.readRecByNameIdx() ";
		IGiKbRuleCart buff = readDerivedByNameIdx( Authorization,
			TenantId,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbRuleCart.CLASS_CODE ) ) {
			return( (IGiKbRuleCart)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbRuleCart updateRuleCart( IGiKbAuthorization Authorization,
		IGiKbRuleCart iBuff )
	{
		GiKbBuffRuleCart Buff = (GiKbBuffRuleCart)ensureRec(iBuff);
		GiKbBuffRuleCartPKey pkey = (GiKbBuffRuleCartPKey)(schema.getGiKbBuffFactory().getFactoryRuleCart().newPKey());
		pkey = (GiKbBuffRuleCartPKey)Buff.getPKey();
		GiKbBuffRuleCart existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateRuleCart",
				"Existing record not found",
				"Existing record not found",
				"RuleCart",
				"RuleCart",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateRuleCart",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffRuleCartByTenantIdxKey existingKeyTenantIdx = (GiKbBuffRuleCartByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryRuleCart().newByTenantIdxKey();
		existingKeyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		GiKbBuffRuleCartByTenantIdxKey newKeyTenantIdx = (GiKbBuffRuleCartByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryRuleCart().newByTenantIdxKey();
		newKeyTenantIdx.setRequiredTenantId( Buff.getRequiredTenantId() );

		GiKbBuffRuleCartByNameIdxKey existingKeyNameIdx = (GiKbBuffRuleCartByNameIdxKey)schema.getGiKbBuffFactory().getFactoryRuleCart().newByNameIdxKey();
		existingKeyNameIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		existingKeyNameIdx.setRequiredName( existing.getRequiredName() );

		GiKbBuffRuleCartByNameIdxKey newKeyNameIdx = (GiKbBuffRuleCartByNameIdxKey)schema.getGiKbBuffFactory().getFactoryRuleCart().newByNameIdxKey();
		newKeyNameIdx.setRequiredTenantId( Buff.getRequiredTenantId() );
		newKeyNameIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyNameIdx.equals( newKeyNameIdx ) ) {
			if( dictByNameIdx.containsKey( newKeyNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateRuleCart",
					"RuleCartName",
					"RuleCartName",
					newKeyNameIdx );
			}
		}

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableTenant().readDerivedByIdIdx( Authorization,
						Buff.getRequiredTenantId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateRuleCart",
						"Container",
						"Container",
						"Tenant",
						"Tenant",
						"Tenant",
						"Tenant",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffRuleCartPKey, GiKbBuffRuleCart > subdict;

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
			subdict = new HashMap< GiKbBuffRuleCartPKey, GiKbBuffRuleCart >();
			dictByTenantIdx.put( newKeyTenantIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByNameIdx.remove( existingKeyNameIdx );
		dictByNameIdx.put( newKeyNameIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteRuleCart( IGiKbAuthorization Authorization,
		IGiKbRuleCart iBuff )
	{
		final String S_ProcName = "GiKbRamRuleCartTable.deleteRuleCart() ";
		GiKbBuffRuleCart Buff = (GiKbBuffRuleCart)ensureRec(iBuff);
		int classCode;
		GiKbBuffRuleCartPKey pkey = (GiKbBuffRuleCartPKey)(Buff.getPKey());
		GiKbBuffRuleCart existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteRuleCart",
				pkey );
		}
					schema.getTableGenItem().deleteGenItemByCartIdx( Authorization,
						existing.getRequiredTenantId(),
						existing.getRequiredId() );
		GiKbBuffRuleCartByTenantIdxKey keyTenantIdx = (GiKbBuffRuleCartByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryRuleCart().newByTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		GiKbBuffRuleCartByNameIdxKey keyNameIdx = (GiKbBuffRuleCartByNameIdxKey)schema.getGiKbBuffFactory().getFactoryRuleCart().newByNameIdxKey();
		keyNameIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyNameIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< GiKbBuffRuleCartPKey, GiKbBuffRuleCart > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByTenantIdx.get( keyTenantIdx );
		subdict.remove( pkey );

		dictByNameIdx.remove( keyNameIdx );

	}
	@Override
	public void deleteRuleCartByIdIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long Id )
	{
		GiKbBuffRuleCartPKey key = (GiKbBuffRuleCartPKey)(schema.getGiKbBuffFactory().getFactoryRuleCart().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredId( Id );
		deleteRuleCartByIdIdx( Authorization, key );
	}

	@Override
	public void deleteRuleCartByIdIdx( IGiKbAuthorization Authorization,
		IGiKbRuleCartPKey PKey )
	{
		GiKbBuffRuleCartPKey key = (GiKbBuffRuleCartPKey)(schema.getGiKbBuffFactory().getFactoryRuleCart().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredId( PKey.getRequiredId() );
		GiKbBuffRuleCartPKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffRuleCart cur;
		LinkedList<GiKbBuffRuleCart> matchSet = new LinkedList<GiKbBuffRuleCart>();
		Iterator<GiKbBuffRuleCart> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffRuleCart> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffRuleCart)(schema.getTableRuleCart().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() ));
			deleteRuleCart( Authorization, cur );
		}
	}

	@Override
	public void deleteRuleCartByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		GiKbBuffRuleCartByTenantIdxKey key = (GiKbBuffRuleCartByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryRuleCart().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteRuleCartByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteRuleCartByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbRuleCartByTenantIdxKey argKey )
	{
		GiKbBuffRuleCart cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffRuleCart> matchSet = new LinkedList<GiKbBuffRuleCart>();
		Iterator<GiKbBuffRuleCart> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffRuleCart> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffRuleCart)(schema.getTableRuleCart().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() ));
			deleteRuleCart( Authorization, cur );
		}
	}

	@Override
	public void deleteRuleCartByNameIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		String argName )
	{
		GiKbBuffRuleCartByNameIdxKey key = (GiKbBuffRuleCartByNameIdxKey)schema.getGiKbBuffFactory().getFactoryRuleCart().newByNameIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredName( argName );
		deleteRuleCartByNameIdx( Authorization, key );
	}

	@Override
	public void deleteRuleCartByNameIdx( IGiKbAuthorization Authorization,
		IGiKbRuleCartByNameIdxKey argKey )
	{
		GiKbBuffRuleCart cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffRuleCart> matchSet = new LinkedList<GiKbBuffRuleCart>();
		Iterator<GiKbBuffRuleCart> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffRuleCart> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffRuleCart)(schema.getTableRuleCart().readDerivedByIdIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredId() ));
			deleteRuleCart( Authorization, cur );
		}
	}
}

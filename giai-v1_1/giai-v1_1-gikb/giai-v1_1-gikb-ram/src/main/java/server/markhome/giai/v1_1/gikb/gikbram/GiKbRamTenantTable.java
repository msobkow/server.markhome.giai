
// Description: Java 25 in-memory RAM DbIO implementation for Tenant.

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
 *	GiKbRamTenantTable in-memory RAM DbIO implementation
 *	for Tenant.
 */
public class GiKbRamTenantTable
	implements IGiKbTenantTable
{
	private IGiKbSchema schema;
	private Map< $implCommaIJavaOptAtomType$,
				GiKbBuffTenant > dictByPKey
		= new HashMap< $implCommaIJavaOptAtomType$,
				GiKbBuffTenant >();
	private Map< GiKbBuffTenantByClusterIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffTenant >> dictByClusterIdx
		= new HashMap< GiKbBuffTenantByClusterIdxKey,
				Map< $implCommaIJavaOptAtomType$,
					GiKbBuffTenant >>();
	private Map< GiKbBuffTenantByUNameIdxKey,
			GiKbBuffTenant > dictByUNameIdx
		= new HashMap< GiKbBuffTenantByUNameIdxKey,
			GiKbBuffTenant >();

	public GiKbRamTenantTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffTenant ensureRec(IGiKbTenant rec) {
		return (((GiKbBuffTenantFactoryService)(schema.getGiKbBuffFactory().getFactoryTenant())).ensureRec(rec));
	}

	@Override
	public IGiKbTenant createTenant( IGiKbAuthorization Authorization,
		IGiKbTenant iBuff )
	{
		final String S_ProcName = "createTenant";
		
		GiKbBuffTenant Buff = (GiKbBuffTenant)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey;
		pkey = schema.nextTenantIdGen();
		Buff.setRequiredId( pkey );
		GiKbBuffTenantByClusterIdxKey keyClusterIdx = (GiKbBuffTenantByClusterIdxKey)schema.getGiKbBuffFactory().getFactoryTenant().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		GiKbBuffTenantByUNameIdxKey keyUNameIdx = (GiKbBuffTenantByUNameIdxKey)schema.getGiKbBuffFactory().getFactoryTenant().newByUNameIdxKey();
		keyUNameIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		keyUNameIdx.setRequiredTenantName( Buff.getRequiredTenantName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUNameIdx.containsKey( keyUNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"TenantUNameIdx",
				"TenantUNameIdx",
				keyUNameIdx );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableCluster().readDerivedByIdIdx( Authorization,
						Buff.getRequiredClusterId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"TenantCluster",
						"TenantCluster",
						"Cluster",
						"Cluster",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< $implCommaIJavaOptAtomType$, GiKbBuffTenant > subdictClusterIdx;
		if( dictByClusterIdx.containsKey( keyClusterIdx ) ) {
			subdictClusterIdx = dictByClusterIdx.get( keyClusterIdx );
		}
		else {
			subdictClusterIdx = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffTenant >();
			dictByClusterIdx.put( keyClusterIdx, subdictClusterIdx );
		}
		subdictClusterIdx.put( pkey, Buff );

		dictByUNameIdx.put( keyUNameIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbTenant.CLASS_CODE) {
				GiKbBuffTenant retbuff = ((GiKbBuffTenant)(schema.getGiKbBuffFactory().getFactoryTenant().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbTenant readDerived( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamTenant.readDerived";
		IGiKbTenant buff;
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
	public IGiKbTenant lockDerived( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamTenant.lockDerived";
		IGiKbTenant buff;
		if( dictByPKey.containsKey( PKey ) ) {
			buff = dictByPKey.get( PKey );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTenant[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamTenant.readAllDerived";
		IGiKbTenant[] retList = new IGiKbTenant[ dictByPKey.values().size() ];
		Iterator< GiKbBuffTenant > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbTenant[] readDerivedByClusterIdx( IGiKbAuthorization Authorization,
		long ClusterId )
	{
		final String S_ProcName = "GiKbRamTenant.readDerivedByClusterIdx";
		GiKbBuffTenantByClusterIdxKey key = (GiKbBuffTenantByClusterIdxKey)schema.getGiKbBuffFactory().getFactoryTenant().newByClusterIdxKey();

		key.setRequiredClusterId( ClusterId );
		IGiKbTenant[] recArray;
		if( dictByClusterIdx.containsKey( key ) ) {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffTenant > subdictClusterIdx
				= dictByClusterIdx.get( key );
			recArray = new IGiKbTenant[ subdictClusterIdx.size() ];
			Iterator< GiKbBuffTenant > iter = subdictClusterIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< $implCommaIJavaOptAtomType$, GiKbBuffTenant > subdictClusterIdx
				= new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffTenant >();
			dictByClusterIdx.put( key, subdictClusterIdx );
			recArray = new IGiKbTenant[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbTenant readDerivedByUNameIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		String TenantName )
	{
		final String S_ProcName = "GiKbRamTenant.readDerivedByUNameIdx";
		GiKbBuffTenantByUNameIdxKey key = (GiKbBuffTenantByUNameIdxKey)schema.getGiKbBuffFactory().getFactoryTenant().newByUNameIdxKey();

		key.setRequiredClusterId( ClusterId );
		key.setRequiredTenantName( TenantName );
		IGiKbTenant buff;
		if( dictByUNameIdx.containsKey( key ) ) {
			buff = dictByUNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTenant readDerivedByIdIdx( IGiKbAuthorization Authorization,
		long Id )
	{
		final String S_ProcName = "GiKbRamTenant.readDerivedByIdIdx() ";
		IGiKbTenant buff;
		if( dictByPKey.containsKey( Id ) ) {
			buff = dictByPKey.get( Id );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTenant readRec( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "GiKbRamTenant.readRec";
		IGiKbTenant buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbTenant.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTenant lockRec( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbTenant buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbTenant.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbTenant[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamTenant.readAllRec";
		IGiKbTenant buff;
		ArrayList<IGiKbTenant> filteredList = new ArrayList<IGiKbTenant>();
		IGiKbTenant[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbTenant.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbTenant[0] ) );
	}

	@Override
	public IGiKbTenant readRecByIdIdx( IGiKbAuthorization Authorization,
		long Id )
	{
		final String S_ProcName = "GiKbRamTenant.readRecByIdIdx() ";
		IGiKbTenant buff = readDerivedByIdIdx( Authorization,
			Id );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbTenant.CLASS_CODE ) ) {
			return( (IGiKbTenant)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbTenant[] readRecByClusterIdx( IGiKbAuthorization Authorization,
		long ClusterId )
	{
		final String S_ProcName = "GiKbRamTenant.readRecByClusterIdx() ";
		IGiKbTenant buff;
		ArrayList<IGiKbTenant> filteredList = new ArrayList<IGiKbTenant>();
		IGiKbTenant[] buffList = readDerivedByClusterIdx( Authorization,
			ClusterId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbTenant.CLASS_CODE ) ) {
				filteredList.add( (IGiKbTenant)buff );
			}
		}
		return( filteredList.toArray( new IGiKbTenant[0] ) );
	}

	@Override
	public IGiKbTenant readRecByUNameIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		String TenantName )
	{
		final String S_ProcName = "GiKbRamTenant.readRecByUNameIdx() ";
		IGiKbTenant buff = readDerivedByUNameIdx( Authorization,
			ClusterId,
			TenantName );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbTenant.CLASS_CODE ) ) {
			return( (IGiKbTenant)buff );
		}
		else {
			return( null );
		}
	}

	public IGiKbTenant updateTenant( IGiKbAuthorization Authorization,
		IGiKbTenant iBuff )
	{
		GiKbBuffTenant Buff = (GiKbBuffTenant)ensureRec(iBuff);
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)Buff.getPKey();
		GiKbBuffTenant existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateTenant",
				"Existing record not found",
				"Existing record not found",
				"Tenant",
				"Tenant",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateTenant",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffTenantByClusterIdxKey existingKeyClusterIdx = (GiKbBuffTenantByClusterIdxKey)schema.getGiKbBuffFactory().getFactoryTenant().newByClusterIdxKey();
		existingKeyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		GiKbBuffTenantByClusterIdxKey newKeyClusterIdx = (GiKbBuffTenantByClusterIdxKey)schema.getGiKbBuffFactory().getFactoryTenant().newByClusterIdxKey();
		newKeyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		GiKbBuffTenantByUNameIdxKey existingKeyUNameIdx = (GiKbBuffTenantByUNameIdxKey)schema.getGiKbBuffFactory().getFactoryTenant().newByUNameIdxKey();
		existingKeyUNameIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		existingKeyUNameIdx.setRequiredTenantName( existing.getRequiredTenantName() );

		GiKbBuffTenantByUNameIdxKey newKeyUNameIdx = (GiKbBuffTenantByUNameIdxKey)schema.getGiKbBuffFactory().getFactoryTenant().newByUNameIdxKey();
		newKeyUNameIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		newKeyUNameIdx.setRequiredTenantName( Buff.getRequiredTenantName() );

		// Check unique indexes

		if( ! existingKeyUNameIdx.equals( newKeyUNameIdx ) ) {
			if( dictByUNameIdx.containsKey( newKeyUNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateTenant",
					"TenantUNameIdx",
					"TenantUNameIdx",
					newKeyUNameIdx );
			}
		}

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableCluster().readDerivedByIdIdx( Authorization,
						Buff.getRequiredClusterId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateTenant",
						"Container",
						"Container",
						"TenantCluster",
						"TenantCluster",
						"Cluster",
						"Cluster",
						null );
				}
			}
		}

		// Update is valid

		Map< $implCommaIJavaOptAtomType$, GiKbBuffTenant > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByClusterIdx.get( existingKeyClusterIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByClusterIdx.containsKey( newKeyClusterIdx ) ) {
			subdict = dictByClusterIdx.get( newKeyClusterIdx );
		}
		else {
			subdict = new HashMap< $implCommaIJavaOptAtomType$, GiKbBuffTenant >();
			dictByClusterIdx.put( newKeyClusterIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByUNameIdx.remove( existingKeyUNameIdx );
		dictByUNameIdx.put( newKeyUNameIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteTenant( IGiKbAuthorization Authorization,
		IGiKbTenant iBuff )
	{
		final String S_ProcName = "GiKbRamTenantTable.deleteTenant() ";
		GiKbBuffTenant Buff = (GiKbBuffTenant)ensureRec(iBuff);
		int classCode;
		$implCommaIJavaOptAtomType$ pkey = ($implCommaIJavaOptAtomType$)(Buff.getPKey());
		GiKbBuffTenant existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteTenant",
				pkey );
		}
					schema.getTableRuleCart().deleteRuleCartByTenantIdx( Authorization,
						existing.getRequiredId() );
		GiKbBuffTSecGroup buffDelIncludedByGroup;
		IGiKbTSecGroup arrDelIncludedByGroup[] = schema.getTableTSecGroup().readDerivedByTenantIdx( Authorization,
			existing.getRequiredId() );
		for( int idxDelIncludedByGroup = 0; idxDelIncludedByGroup < arrDelIncludedByGroup.length; idxDelIncludedByGroup++ ) {
			buffDelIncludedByGroup = (GiKbBuffTSecGroup)(arrDelIncludedByGroup[idxDelIncludedByGroup]);
					schema.getTableTSecGrpInc().deleteTSecGrpIncByIncludeIdx( Authorization,
						buffDelIncludedByGroup.getRequiredTenantId(),
						buffDelIncludedByGroup.getRequiredTSecGroupId() );
		}
		GiKbBuffTSecGroup buffDelGrpMembs;
		IGiKbTSecGroup arrDelGrpMembs[] = schema.getTableTSecGroup().readDerivedByTenantIdx( Authorization,
			existing.getRequiredId() );
		for( int idxDelGrpMembs = 0; idxDelGrpMembs < arrDelGrpMembs.length; idxDelGrpMembs++ ) {
			buffDelGrpMembs = (GiKbBuffTSecGroup)(arrDelGrpMembs[idxDelGrpMembs]);
					schema.getTableTSecGrpMemb().deleteTSecGrpMembByGroupIdx( Authorization,
						buffDelGrpMembs.getRequiredTenantId(),
						buffDelGrpMembs.getRequiredTSecGroupId() );
		}
		GiKbBuffTSecGroup buffDelGrpIncs;
		IGiKbTSecGroup arrDelGrpIncs[] = schema.getTableTSecGroup().readDerivedByTenantIdx( Authorization,
			existing.getRequiredId() );
		for( int idxDelGrpIncs = 0; idxDelGrpIncs < arrDelGrpIncs.length; idxDelGrpIncs++ ) {
			buffDelGrpIncs = (GiKbBuffTSecGroup)(arrDelGrpIncs[idxDelGrpIncs]);
					schema.getTableTSecGrpInc().deleteTSecGrpIncByGroupIdx( Authorization,
						buffDelGrpIncs.getRequiredTenantId(),
						buffDelGrpIncs.getRequiredTSecGroupId() );
		}
					schema.getTableTSecGroup().deleteTSecGroupByTenantIdx( Authorization,
						existing.getRequiredId() );
		GiKbBuffTenantByClusterIdxKey keyClusterIdx = (GiKbBuffTenantByClusterIdxKey)schema.getGiKbBuffFactory().getFactoryTenant().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		GiKbBuffTenantByUNameIdxKey keyUNameIdx = (GiKbBuffTenantByUNameIdxKey)schema.getGiKbBuffFactory().getFactoryTenant().newByUNameIdxKey();
		keyUNameIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyUNameIdx.setRequiredTenantName( existing.getRequiredTenantName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< $implCommaIJavaOptAtomType$, GiKbBuffTenant > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByClusterIdx.get( keyClusterIdx );
		subdict.remove( pkey );

		dictByUNameIdx.remove( keyUNameIdx );

	}
	@Override
	public void deleteTenantByIdIdx( IGiKbAuthorization Authorization,
		$implCommaIJavaOptAtomType$ argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffTenant cur;
		LinkedList<GiKbBuffTenant> matchSet = new LinkedList<GiKbBuffTenant>();
		Iterator<GiKbBuffTenant> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffTenant> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffTenant)(schema.getTableTenant().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTenant( Authorization, cur );
		}
	}

	@Override
	public void deleteTenantByClusterIdx( IGiKbAuthorization Authorization,
		long argClusterId )
	{
		GiKbBuffTenantByClusterIdxKey key = (GiKbBuffTenantByClusterIdxKey)schema.getGiKbBuffFactory().getFactoryTenant().newByClusterIdxKey();
		key.setRequiredClusterId( argClusterId );
		deleteTenantByClusterIdx( Authorization, key );
	}

	@Override
	public void deleteTenantByClusterIdx( IGiKbAuthorization Authorization,
		IGiKbTenantByClusterIdxKey argKey )
	{
		GiKbBuffTenant cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffTenant> matchSet = new LinkedList<GiKbBuffTenant>();
		Iterator<GiKbBuffTenant> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffTenant> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffTenant)(schema.getTableTenant().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTenant( Authorization, cur );
		}
	}

	@Override
	public void deleteTenantByUNameIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		String argTenantName )
	{
		GiKbBuffTenantByUNameIdxKey key = (GiKbBuffTenantByUNameIdxKey)schema.getGiKbBuffFactory().getFactoryTenant().newByUNameIdxKey();
		key.setRequiredClusterId( argClusterId );
		key.setRequiredTenantName( argTenantName );
		deleteTenantByUNameIdx( Authorization, key );
	}

	@Override
	public void deleteTenantByUNameIdx( IGiKbAuthorization Authorization,
		IGiKbTenantByUNameIdxKey argKey )
	{
		GiKbBuffTenant cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffTenant> matchSet = new LinkedList<GiKbBuffTenant>();
		Iterator<GiKbBuffTenant> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffTenant> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffTenant)(schema.getTableTenant().readDerivedByIdIdx( Authorization,
				cur.getRequiredId() ));
			deleteTenant( Authorization, cur );
		}
	}
}

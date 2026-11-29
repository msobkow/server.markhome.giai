
// Description: Java 25 in-memory RAM DbIO implementation for SecGroup.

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
 *	GiKbRamSecGroupTable in-memory RAM DbIO implementation
 *	for SecGroup.
 */
public class GiKbRamSecGroupTable
	implements IGiKbSecGroupTable
{
	private IGiKbSchema schema;
	private Map< IGiKbSecGroupPKey,
				GiKbBuffSecGroup > dictByPKey
		= new HashMap< IGiKbSecGroupPKey,
				GiKbBuffSecGroup >();
	private Map< GiKbBuffSecGroupByClusterIdxKey,
				Map< GiKbBuffSecGroupPKey,
					GiKbBuffSecGroup >> dictByClusterIdx
		= new HashMap< GiKbBuffSecGroupByClusterIdxKey,
				Map< GiKbBuffSecGroupPKey,
					GiKbBuffSecGroup >>();
	private Map< GiKbBuffSecGroupByClusterVisIdxKey,
				Map< GiKbBuffSecGroupPKey,
					GiKbBuffSecGroup >> dictByClusterVisIdx
		= new HashMap< GiKbBuffSecGroupByClusterVisIdxKey,
				Map< GiKbBuffSecGroupPKey,
					GiKbBuffSecGroup >>();
	private Map< GiKbBuffSecGroupByUNameIdxKey,
			GiKbBuffSecGroup > dictByUNameIdx
		= new HashMap< GiKbBuffSecGroupByUNameIdxKey,
			GiKbBuffSecGroup >();

	public GiKbRamSecGroupTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffSecGroup ensureRec(IGiKbSecGroup rec) {
		return (((GiKbBuffSecGroupFactoryService)(schema.getGiKbBuffFactory().getFactorySecGroup())).ensureRec(rec));
	}

	@Override
	public IGiKbSecGroup createSecGroup( IGiKbAuthorization Authorization,
		IGiKbSecGroup iBuff )
	{
		final String S_ProcName = "createSecGroup";
		
		GiKbBuffSecGroup Buff = (GiKbBuffSecGroup)ensureRec(iBuff);
		GiKbBuffSecGroupPKey pkey = (GiKbBuffSecGroupPKey)(schema.getGiKbBuffFactory().getFactorySecGroup().newPKey());
		pkey.setRequiredClusterId(Buff.getRequiredClusterId());
		pkey.setRequiredClusterId( Buff.getRequiredClusterId() );
		pkey.setRequiredSecGroupId( schema.nextSecGroupIdGen() );
		Buff.setRequiredContainerCluster( pkey.getRequiredClusterId() );
		Buff.setRequiredClusterId( pkey.getRequiredClusterId() );
		Buff.setRequiredSecGroupId( pkey.getRequiredSecGroupId() );
		GiKbBuffSecGroupByClusterIdxKey keyClusterIdx = (GiKbBuffSecGroupByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		GiKbBuffSecGroupByClusterVisIdxKey keyClusterVisIdx = (GiKbBuffSecGroupByClusterVisIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByClusterVisIdxKey();
		keyClusterVisIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		keyClusterVisIdx.setRequiredIsVisible( Buff.getRequiredIsVisible() );

		GiKbBuffSecGroupByUNameIdxKey keyUNameIdx = (GiKbBuffSecGroupByUNameIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByUNameIdxKey();
		keyUNameIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		keyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUNameIdx.containsKey( keyUNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"SecGroupUNameIdx",
				"SecGroupUNameIdx",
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
						"SecGroupCluster",
						"SecGroupCluster",
						"Cluster",
						"Cluster",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< GiKbBuffSecGroupPKey, GiKbBuffSecGroup > subdictClusterIdx;
		if( dictByClusterIdx.containsKey( keyClusterIdx ) ) {
			subdictClusterIdx = dictByClusterIdx.get( keyClusterIdx );
		}
		else {
			subdictClusterIdx = new HashMap< GiKbBuffSecGroupPKey, GiKbBuffSecGroup >();
			dictByClusterIdx.put( keyClusterIdx, subdictClusterIdx );
		}
		subdictClusterIdx.put( pkey, Buff );

		Map< GiKbBuffSecGroupPKey, GiKbBuffSecGroup > subdictClusterVisIdx;
		if( dictByClusterVisIdx.containsKey( keyClusterVisIdx ) ) {
			subdictClusterVisIdx = dictByClusterVisIdx.get( keyClusterVisIdx );
		}
		else {
			subdictClusterVisIdx = new HashMap< GiKbBuffSecGroupPKey, GiKbBuffSecGroup >();
			dictByClusterVisIdx.put( keyClusterVisIdx, subdictClusterVisIdx );
		}
		subdictClusterVisIdx.put( pkey, Buff );

		dictByUNameIdx.put( keyUNameIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbSecGroup.CLASS_CODE) {
				GiKbBuffSecGroup retbuff = ((GiKbBuffSecGroup)(schema.getGiKbBuffFactory().getFactorySecGroup().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbSecGroup readDerived( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecGroupId )
	{
		{	$implCommaIJavaOptAtomType$ testClusterId = ClusterId;
			if (testClusterId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testSecGroupId = SecGroupId;
			if (testSecGroupId == null) {
				return( null );
			}
		}
		GiKbBuffSecGroupPKey key = (GiKbBuffSecGroupPKey)(schema.getGiKbBuffFactory().getFactorySecGroup().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		return( readDerived( Authorization, key ) );
	}

	public IGiKbSecGroup readDerived( IGiKbAuthorization Authorization,
		IGiKbSecGroupPKey PKey )
	{
		final String S_ProcName = "GiKbRamSecGroup.readDerived";
		GiKbBuffSecGroupPKey key = (GiKbBuffSecGroupPKey)(schema.getGiKbBuffFactory().getFactorySecGroup().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredSecGroupId( PKey.getRequiredSecGroupId() );
		IGiKbSecGroup buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGroup lockDerived( IGiKbAuthorization Authorization,
		IGiKbSecGroupPKey PKey )
	{
		final String S_ProcName = "GiKbRamSecGroup.lockDerived";
		GiKbBuffSecGroupPKey key = (GiKbBuffSecGroupPKey)(schema.getGiKbBuffFactory().getFactorySecGroup().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredSecGroupId( PKey.getRequiredSecGroupId() );
		IGiKbSecGroup buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGroup[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamSecGroup.readAllDerived";
		IGiKbSecGroup[] retList = new IGiKbSecGroup[ dictByPKey.values().size() ];
		Iterator< GiKbBuffSecGroup > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbSecGroup[] readDerivedByClusterIdx( IGiKbAuthorization Authorization,
		long ClusterId )
	{
		final String S_ProcName = "GiKbRamSecGroup.readDerivedByClusterIdx";
		GiKbBuffSecGroupByClusterIdxKey key = (GiKbBuffSecGroupByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByClusterIdxKey();

		key.setRequiredClusterId( ClusterId );
		IGiKbSecGroup[] recArray;
		if( dictByClusterIdx.containsKey( key ) ) {
			Map< GiKbBuffSecGroupPKey, GiKbBuffSecGroup > subdictClusterIdx
				= dictByClusterIdx.get( key );
			recArray = new IGiKbSecGroup[ subdictClusterIdx.size() ];
			Iterator< GiKbBuffSecGroup > iter = subdictClusterIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffSecGroupPKey, GiKbBuffSecGroup > subdictClusterIdx
				= new HashMap< GiKbBuffSecGroupPKey, GiKbBuffSecGroup >();
			dictByClusterIdx.put( key, subdictClusterIdx );
			recArray = new IGiKbSecGroup[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecGroup[] readDerivedByClusterVisIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		boolean IsVisible )
	{
		final String S_ProcName = "GiKbRamSecGroup.readDerivedByClusterVisIdx";
		GiKbBuffSecGroupByClusterVisIdxKey key = (GiKbBuffSecGroupByClusterVisIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByClusterVisIdxKey();

		key.setRequiredClusterId( ClusterId );
		key.setRequiredIsVisible( IsVisible );
		IGiKbSecGroup[] recArray;
		if( dictByClusterVisIdx.containsKey( key ) ) {
			Map< GiKbBuffSecGroupPKey, GiKbBuffSecGroup > subdictClusterVisIdx
				= dictByClusterVisIdx.get( key );
			recArray = new IGiKbSecGroup[ subdictClusterVisIdx.size() ];
			Iterator< GiKbBuffSecGroup > iter = subdictClusterVisIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffSecGroupPKey, GiKbBuffSecGroup > subdictClusterVisIdx
				= new HashMap< GiKbBuffSecGroupPKey, GiKbBuffSecGroup >();
			dictByClusterVisIdx.put( key, subdictClusterVisIdx );
			recArray = new IGiKbSecGroup[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecGroup readDerivedByUNameIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		String Name )
	{
		final String S_ProcName = "GiKbRamSecGroup.readDerivedByUNameIdx";
		GiKbBuffSecGroupByUNameIdxKey key = (GiKbBuffSecGroupByUNameIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByUNameIdxKey();

		key.setRequiredClusterId( ClusterId );
		key.setRequiredName( Name );
		IGiKbSecGroup buff;
		if( dictByUNameIdx.containsKey( key ) ) {
			buff = dictByUNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGroup readDerivedByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecGroupId )
	{
		final String S_ProcName = "GiKbRamSecGroup.readDerivedByIdIdx() ";
		GiKbBuffSecGroupPKey key = (GiKbBuffSecGroupPKey)(schema.getGiKbBuffFactory().getFactorySecGroup().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		IGiKbSecGroup buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGroup readRec( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecGroupId )
	{
		GiKbBuffSecGroupPKey key = (GiKbBuffSecGroupPKey)(schema.getGiKbBuffFactory().getFactorySecGroup().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		return( readRec( Authorization, key ) );
	}

	@Override
	public IGiKbSecGroup readRec( IGiKbAuthorization Authorization,
		IGiKbSecGroupPKey PKey )
	{
		final String S_ProcName = "GiKbRamSecGroup.readRec";
		IGiKbSecGroup buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbSecGroup.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGroup lockRec( IGiKbAuthorization Authorization,
		IGiKbSecGroupPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbSecGroup buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbSecGroup.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecGroup[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamSecGroup.readAllRec";
		IGiKbSecGroup buff;
		ArrayList<IGiKbSecGroup> filteredList = new ArrayList<IGiKbSecGroup>();
		IGiKbSecGroup[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGroup.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecGroup[0] ) );
	}

	@Override
	public IGiKbSecGroup readRecByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecGroupId )
	{
		final String S_ProcName = "GiKbRamSecGroup.readRecByIdIdx() ";
		IGiKbSecGroup buff = readDerivedByIdIdx( Authorization,
			ClusterId,
			SecGroupId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGroup.CLASS_CODE ) ) {
			return( (IGiKbSecGroup)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbSecGroup[] readRecByClusterIdx( IGiKbAuthorization Authorization,
		long ClusterId )
	{
		final String S_ProcName = "GiKbRamSecGroup.readRecByClusterIdx() ";
		IGiKbSecGroup buff;
		ArrayList<IGiKbSecGroup> filteredList = new ArrayList<IGiKbSecGroup>();
		IGiKbSecGroup[] buffList = readDerivedByClusterIdx( Authorization,
			ClusterId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGroup.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecGroup)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecGroup[0] ) );
	}

	@Override
	public IGiKbSecGroup[] readRecByClusterVisIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		boolean IsVisible )
	{
		final String S_ProcName = "GiKbRamSecGroup.readRecByClusterVisIdx() ";
		IGiKbSecGroup buff;
		ArrayList<IGiKbSecGroup> filteredList = new ArrayList<IGiKbSecGroup>();
		IGiKbSecGroup[] buffList = readDerivedByClusterVisIdx( Authorization,
			ClusterId,
			IsVisible );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGroup.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecGroup)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecGroup[0] ) );
	}

	@Override
	public IGiKbSecGroup readRecByUNameIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		String Name )
	{
		final String S_ProcName = "GiKbRamSecGroup.readRecByUNameIdx() ";
		IGiKbSecGroup buff = readDerivedByUNameIdx( Authorization,
			ClusterId,
			Name );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecGroup.CLASS_CODE ) ) {
			return( (IGiKbSecGroup)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbSecGroup updateSecGroup( IGiKbAuthorization Authorization,
		IGiKbSecGroup iBuff )
	{
		GiKbBuffSecGroup Buff = (GiKbBuffSecGroup)ensureRec(iBuff);
		GiKbBuffSecGroupPKey pkey = (GiKbBuffSecGroupPKey)(schema.getGiKbBuffFactory().getFactorySecGroup().newPKey());
		pkey = (GiKbBuffSecGroupPKey)Buff.getPKey();
		GiKbBuffSecGroup existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateSecGroup",
				"Existing record not found",
				"Existing record not found",
				"SecGroup",
				"SecGroup",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateSecGroup",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffSecGroupByClusterIdxKey existingKeyClusterIdx = (GiKbBuffSecGroupByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByClusterIdxKey();
		existingKeyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		GiKbBuffSecGroupByClusterIdxKey newKeyClusterIdx = (GiKbBuffSecGroupByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByClusterIdxKey();
		newKeyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		GiKbBuffSecGroupByClusterVisIdxKey existingKeyClusterVisIdx = (GiKbBuffSecGroupByClusterVisIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByClusterVisIdxKey();
		existingKeyClusterVisIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		existingKeyClusterVisIdx.setRequiredIsVisible( existing.getRequiredIsVisible() );

		GiKbBuffSecGroupByClusterVisIdxKey newKeyClusterVisIdx = (GiKbBuffSecGroupByClusterVisIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByClusterVisIdxKey();
		newKeyClusterVisIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		newKeyClusterVisIdx.setRequiredIsVisible( Buff.getRequiredIsVisible() );

		GiKbBuffSecGroupByUNameIdxKey existingKeyUNameIdx = (GiKbBuffSecGroupByUNameIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByUNameIdxKey();
		existingKeyUNameIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		existingKeyUNameIdx.setRequiredName( existing.getRequiredName() );

		GiKbBuffSecGroupByUNameIdxKey newKeyUNameIdx = (GiKbBuffSecGroupByUNameIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByUNameIdxKey();
		newKeyUNameIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		newKeyUNameIdx.setRequiredName( Buff.getRequiredName() );

		// Check unique indexes

		if( ! existingKeyUNameIdx.equals( newKeyUNameIdx ) ) {
			if( dictByUNameIdx.containsKey( newKeyUNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateSecGroup",
					"SecGroupUNameIdx",
					"SecGroupUNameIdx",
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
						"updateSecGroup",
						"Container",
						"Container",
						"SecGroupCluster",
						"SecGroupCluster",
						"Cluster",
						"Cluster",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffSecGroupPKey, GiKbBuffSecGroup > subdict;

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
			subdict = new HashMap< GiKbBuffSecGroupPKey, GiKbBuffSecGroup >();
			dictByClusterIdx.put( newKeyClusterIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByClusterVisIdx.get( existingKeyClusterVisIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByClusterVisIdx.containsKey( newKeyClusterVisIdx ) ) {
			subdict = dictByClusterVisIdx.get( newKeyClusterVisIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffSecGroupPKey, GiKbBuffSecGroup >();
			dictByClusterVisIdx.put( newKeyClusterVisIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByUNameIdx.remove( existingKeyUNameIdx );
		dictByUNameIdx.put( newKeyUNameIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteSecGroup( IGiKbAuthorization Authorization,
		IGiKbSecGroup iBuff )
	{
		final String S_ProcName = "GiKbRamSecGroupTable.deleteSecGroup() ";
		GiKbBuffSecGroup Buff = (GiKbBuffSecGroup)ensureRec(iBuff);
		int classCode;
		GiKbBuffSecGroupPKey pkey = (GiKbBuffSecGroupPKey)(Buff.getPKey());
		GiKbBuffSecGroup existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteSecGroup",
				pkey );
		}
					schema.getTableSecGroupForm().deleteSecGroupFormByGroupIdx( Authorization,
						existing.getRequiredClusterId(),
						existing.getRequiredSecGroupId() );
					schema.getTableSecGrpInc().deleteSecGrpIncByIncludeIdx( Authorization,
						existing.getRequiredClusterId(),
						existing.getRequiredSecGroupId() );
					schema.getTableSecGrpMemb().deleteSecGrpMembByGroupIdx( Authorization,
						existing.getRequiredClusterId(),
						existing.getRequiredSecGroupId() );
					schema.getTableSecGrpInc().deleteSecGrpIncByGroupIdx( Authorization,
						existing.getRequiredClusterId(),
						existing.getRequiredSecGroupId() );
		GiKbBuffSecGroupByClusterIdxKey keyClusterIdx = (GiKbBuffSecGroupByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		GiKbBuffSecGroupByClusterVisIdxKey keyClusterVisIdx = (GiKbBuffSecGroupByClusterVisIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByClusterVisIdxKey();
		keyClusterVisIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyClusterVisIdx.setRequiredIsVisible( existing.getRequiredIsVisible() );

		GiKbBuffSecGroupByUNameIdxKey keyUNameIdx = (GiKbBuffSecGroupByUNameIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByUNameIdxKey();
		keyUNameIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyUNameIdx.setRequiredName( existing.getRequiredName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< GiKbBuffSecGroupPKey, GiKbBuffSecGroup > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByClusterIdx.get( keyClusterIdx );
		subdict.remove( pkey );

		subdict = dictByClusterVisIdx.get( keyClusterVisIdx );
		subdict.remove( pkey );

		dictByUNameIdx.remove( keyUNameIdx );

	}
	@Override
	public void deleteSecGroupByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		int SecGroupId )
	{
		GiKbBuffSecGroupPKey key = (GiKbBuffSecGroupPKey)(schema.getGiKbBuffFactory().getFactorySecGroup().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredSecGroupId( SecGroupId );
		deleteSecGroupByIdIdx( Authorization, key );
	}

	@Override
	public void deleteSecGroupByIdIdx( IGiKbAuthorization Authorization,
		IGiKbSecGroupPKey PKey )
	{
		GiKbBuffSecGroupPKey key = (GiKbBuffSecGroupPKey)(schema.getGiKbBuffFactory().getFactorySecGroup().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredSecGroupId( PKey.getRequiredSecGroupId() );
		GiKbBuffSecGroupPKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffSecGroup cur;
		LinkedList<GiKbBuffSecGroup> matchSet = new LinkedList<GiKbBuffSecGroup>();
		Iterator<GiKbBuffSecGroup> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecGroup> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecGroup)(schema.getTableSecGroup().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecGroupId() ));
			deleteSecGroup( Authorization, cur );
		}
	}

	@Override
	public void deleteSecGroupByClusterIdx( IGiKbAuthorization Authorization,
		long argClusterId )
	{
		GiKbBuffSecGroupByClusterIdxKey key = (GiKbBuffSecGroupByClusterIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByClusterIdxKey();
		key.setRequiredClusterId( argClusterId );
		deleteSecGroupByClusterIdx( Authorization, key );
	}

	@Override
	public void deleteSecGroupByClusterIdx( IGiKbAuthorization Authorization,
		IGiKbSecGroupByClusterIdxKey argKey )
	{
		GiKbBuffSecGroup cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecGroup> matchSet = new LinkedList<GiKbBuffSecGroup>();
		Iterator<GiKbBuffSecGroup> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecGroup> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecGroup)(schema.getTableSecGroup().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecGroupId() ));
			deleteSecGroup( Authorization, cur );
		}
	}

	@Override
	public void deleteSecGroupByClusterVisIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		boolean argIsVisible )
	{
		GiKbBuffSecGroupByClusterVisIdxKey key = (GiKbBuffSecGroupByClusterVisIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByClusterVisIdxKey();
		key.setRequiredClusterId( argClusterId );
		key.setRequiredIsVisible( argIsVisible );
		deleteSecGroupByClusterVisIdx( Authorization, key );
	}

	@Override
	public void deleteSecGroupByClusterVisIdx( IGiKbAuthorization Authorization,
		IGiKbSecGroupByClusterVisIdxKey argKey )
	{
		GiKbBuffSecGroup cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecGroup> matchSet = new LinkedList<GiKbBuffSecGroup>();
		Iterator<GiKbBuffSecGroup> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecGroup> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecGroup)(schema.getTableSecGroup().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecGroupId() ));
			deleteSecGroup( Authorization, cur );
		}
	}

	@Override
	public void deleteSecGroupByUNameIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		String argName )
	{
		GiKbBuffSecGroupByUNameIdxKey key = (GiKbBuffSecGroupByUNameIdxKey)schema.getGiKbBuffFactory().getFactorySecGroup().newByUNameIdxKey();
		key.setRequiredClusterId( argClusterId );
		key.setRequiredName( argName );
		deleteSecGroupByUNameIdx( Authorization, key );
	}

	@Override
	public void deleteSecGroupByUNameIdx( IGiKbAuthorization Authorization,
		IGiKbSecGroupByUNameIdxKey argKey )
	{
		GiKbBuffSecGroup cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecGroup> matchSet = new LinkedList<GiKbBuffSecGroup>();
		Iterator<GiKbBuffSecGroup> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecGroup> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecGroup)(schema.getTableSecGroup().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredSecGroupId() ));
			deleteSecGroup( Authorization, cur );
		}
	}
}

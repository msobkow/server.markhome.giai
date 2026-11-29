
// Description: Java 25 in-memory RAM DbIO implementation for HostNode.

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
 *	GiKbRamHostNodeTable in-memory RAM DbIO implementation
 *	for HostNode.
 */
public class GiKbRamHostNodeTable
	implements IGiKbHostNodeTable
{
	private IGiKbSchema schema;
	private Map< IGiKbHostNodePKey,
				GiKbBuffHostNode > dictByPKey
		= new HashMap< IGiKbHostNodePKey,
				GiKbBuffHostNode >();
	private Map< GiKbBuffHostNodeByClusterIdxKey,
				Map< GiKbBuffHostNodePKey,
					GiKbBuffHostNode >> dictByClusterIdx
		= new HashMap< GiKbBuffHostNodeByClusterIdxKey,
				Map< GiKbBuffHostNodePKey,
					GiKbBuffHostNode >>();
	private Map< GiKbBuffHostNodeByUDescrIdxKey,
			GiKbBuffHostNode > dictByUDescrIdx
		= new HashMap< GiKbBuffHostNodeByUDescrIdxKey,
			GiKbBuffHostNode >();
	private Map< GiKbBuffHostNodeByHostNameIdxKey,
			GiKbBuffHostNode > dictByHostNameIdx
		= new HashMap< GiKbBuffHostNodeByHostNameIdxKey,
			GiKbBuffHostNode >();

	public GiKbRamHostNodeTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffHostNode ensureRec(IGiKbHostNode rec) {
		return (((GiKbBuffHostNodeFactoryService)(schema.getGiKbBuffFactory().getFactoryHostNode())).ensureRec(rec));
	}

	@Override
	public IGiKbHostNode createHostNode( IGiKbAuthorization Authorization,
		IGiKbHostNode iBuff )
	{
		final String S_ProcName = "createHostNode";
		
		GiKbBuffHostNode Buff = (GiKbBuffHostNode)ensureRec(iBuff);
		GiKbBuffHostNodePKey pkey = (GiKbBuffHostNodePKey)(schema.getGiKbBuffFactory().getFactoryHostNode().newPKey());
		pkey.setRequiredClusterId(Buff.getRequiredClusterId());
		pkey.setRequiredClusterId( Buff.getRequiredClusterId() );
		pkey.setRequiredHostNodeId( schema.nextHostNodeIdGen() );
		Buff.setRequiredContainerCluster( pkey.getRequiredClusterId() );
		Buff.setRequiredClusterId( pkey.getRequiredClusterId() );
		Buff.setRequiredHostNodeId( pkey.getRequiredHostNodeId() );
		GiKbBuffHostNodeByClusterIdxKey keyClusterIdx = (GiKbBuffHostNodeByClusterIdxKey)schema.getGiKbBuffFactory().getFactoryHostNode().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		GiKbBuffHostNodeByUDescrIdxKey keyUDescrIdx = (GiKbBuffHostNodeByUDescrIdxKey)schema.getGiKbBuffFactory().getFactoryHostNode().newByUDescrIdxKey();
		keyUDescrIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		keyUDescrIdx.setRequiredDescription( Buff.getRequiredDescription() );

		GiKbBuffHostNodeByHostNameIdxKey keyHostNameIdx = (GiKbBuffHostNodeByHostNameIdxKey)schema.getGiKbBuffFactory().getFactoryHostNode().newByHostNameIdxKey();
		keyHostNameIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		keyHostNameIdx.setRequiredHostName( Buff.getRequiredHostName() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByUDescrIdx.containsKey( keyUDescrIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"HostNodeUDescrIdx",
				"HostNodeUDescrIdx",
				keyUDescrIdx );
		}

		if( dictByHostNameIdx.containsKey( keyHostNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"HostNodeUHostNameIdx",
				"HostNodeUHostNameIdx",
				keyHostNameIdx );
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
						"HostNodeCluster",
						"HostNodeCluster",
						"Cluster",
						"Cluster",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< GiKbBuffHostNodePKey, GiKbBuffHostNode > subdictClusterIdx;
		if( dictByClusterIdx.containsKey( keyClusterIdx ) ) {
			subdictClusterIdx = dictByClusterIdx.get( keyClusterIdx );
		}
		else {
			subdictClusterIdx = new HashMap< GiKbBuffHostNodePKey, GiKbBuffHostNode >();
			dictByClusterIdx.put( keyClusterIdx, subdictClusterIdx );
		}
		subdictClusterIdx.put( pkey, Buff );

		dictByUDescrIdx.put( keyUDescrIdx, Buff );

		dictByHostNameIdx.put( keyHostNameIdx, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbHostNode.CLASS_CODE) {
				GiKbBuffHostNode retbuff = ((GiKbBuffHostNode)(schema.getGiKbBuffFactory().getFactoryHostNode().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbHostNode readDerived( IGiKbAuthorization Authorization,
		long ClusterId,
		long HostNodeId )
	{
		{	$implCommaIJavaOptAtomType$ testClusterId = ClusterId;
			if (testClusterId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testHostNodeId = HostNodeId;
			if (testHostNodeId == null) {
				return( null );
			}
		}
		GiKbBuffHostNodePKey key = (GiKbBuffHostNodePKey)(schema.getGiKbBuffFactory().getFactoryHostNode().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredHostNodeId( HostNodeId );
		return( readDerived( Authorization, key ) );
	}

	public IGiKbHostNode readDerived( IGiKbAuthorization Authorization,
		IGiKbHostNodePKey PKey )
	{
		final String S_ProcName = "GiKbRamHostNode.readDerived";
		GiKbBuffHostNodePKey key = (GiKbBuffHostNodePKey)(schema.getGiKbBuffFactory().getFactoryHostNode().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredHostNodeId( PKey.getRequiredHostNodeId() );
		IGiKbHostNode buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbHostNode lockDerived( IGiKbAuthorization Authorization,
		IGiKbHostNodePKey PKey )
	{
		final String S_ProcName = "GiKbRamHostNode.lockDerived";
		GiKbBuffHostNodePKey key = (GiKbBuffHostNodePKey)(schema.getGiKbBuffFactory().getFactoryHostNode().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredHostNodeId( PKey.getRequiredHostNodeId() );
		IGiKbHostNode buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbHostNode[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamHostNode.readAllDerived";
		IGiKbHostNode[] retList = new IGiKbHostNode[ dictByPKey.values().size() ];
		Iterator< GiKbBuffHostNode > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbHostNode[] readDerivedByClusterIdx( IGiKbAuthorization Authorization,
		long ClusterId )
	{
		final String S_ProcName = "GiKbRamHostNode.readDerivedByClusterIdx";
		GiKbBuffHostNodeByClusterIdxKey key = (GiKbBuffHostNodeByClusterIdxKey)schema.getGiKbBuffFactory().getFactoryHostNode().newByClusterIdxKey();

		key.setRequiredClusterId( ClusterId );
		IGiKbHostNode[] recArray;
		if( dictByClusterIdx.containsKey( key ) ) {
			Map< GiKbBuffHostNodePKey, GiKbBuffHostNode > subdictClusterIdx
				= dictByClusterIdx.get( key );
			recArray = new IGiKbHostNode[ subdictClusterIdx.size() ];
			Iterator< GiKbBuffHostNode > iter = subdictClusterIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffHostNodePKey, GiKbBuffHostNode > subdictClusterIdx
				= new HashMap< GiKbBuffHostNodePKey, GiKbBuffHostNode >();
			dictByClusterIdx.put( key, subdictClusterIdx );
			recArray = new IGiKbHostNode[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbHostNode readDerivedByUDescrIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		String Description )
	{
		final String S_ProcName = "GiKbRamHostNode.readDerivedByUDescrIdx";
		GiKbBuffHostNodeByUDescrIdxKey key = (GiKbBuffHostNodeByUDescrIdxKey)schema.getGiKbBuffFactory().getFactoryHostNode().newByUDescrIdxKey();

		key.setRequiredClusterId( ClusterId );
		key.setRequiredDescription( Description );
		IGiKbHostNode buff;
		if( dictByUDescrIdx.containsKey( key ) ) {
			buff = dictByUDescrIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbHostNode readDerivedByHostNameIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		String HostName )
	{
		final String S_ProcName = "GiKbRamHostNode.readDerivedByHostNameIdx";
		GiKbBuffHostNodeByHostNameIdxKey key = (GiKbBuffHostNodeByHostNameIdxKey)schema.getGiKbBuffFactory().getFactoryHostNode().newByHostNameIdxKey();

		key.setRequiredClusterId( ClusterId );
		key.setRequiredHostName( HostName );
		IGiKbHostNode buff;
		if( dictByHostNameIdx.containsKey( key ) ) {
			buff = dictByHostNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbHostNode readDerivedByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		long HostNodeId )
	{
		final String S_ProcName = "GiKbRamHostNode.readDerivedByIdIdx() ";
		GiKbBuffHostNodePKey key = (GiKbBuffHostNodePKey)(schema.getGiKbBuffFactory().getFactoryHostNode().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredHostNodeId( HostNodeId );
		IGiKbHostNode buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbHostNode readRec( IGiKbAuthorization Authorization,
		long ClusterId,
		long HostNodeId )
	{
		GiKbBuffHostNodePKey key = (GiKbBuffHostNodePKey)(schema.getGiKbBuffFactory().getFactoryHostNode().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredHostNodeId( HostNodeId );
		return( readRec( Authorization, key ) );
	}

	@Override
	public IGiKbHostNode readRec( IGiKbAuthorization Authorization,
		IGiKbHostNodePKey PKey )
	{
		final String S_ProcName = "GiKbRamHostNode.readRec";
		IGiKbHostNode buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbHostNode.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbHostNode lockRec( IGiKbAuthorization Authorization,
		IGiKbHostNodePKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbHostNode buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbHostNode.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbHostNode[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamHostNode.readAllRec";
		IGiKbHostNode buff;
		ArrayList<IGiKbHostNode> filteredList = new ArrayList<IGiKbHostNode>();
		IGiKbHostNode[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbHostNode.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbHostNode[0] ) );
	}

	@Override
	public IGiKbHostNode readRecByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		long HostNodeId )
	{
		final String S_ProcName = "GiKbRamHostNode.readRecByIdIdx() ";
		IGiKbHostNode buff = readDerivedByIdIdx( Authorization,
			ClusterId,
			HostNodeId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbHostNode.CLASS_CODE ) ) {
			return( (IGiKbHostNode)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbHostNode[] readRecByClusterIdx( IGiKbAuthorization Authorization,
		long ClusterId )
	{
		final String S_ProcName = "GiKbRamHostNode.readRecByClusterIdx() ";
		IGiKbHostNode buff;
		ArrayList<IGiKbHostNode> filteredList = new ArrayList<IGiKbHostNode>();
		IGiKbHostNode[] buffList = readDerivedByClusterIdx( Authorization,
			ClusterId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbHostNode.CLASS_CODE ) ) {
				filteredList.add( (IGiKbHostNode)buff );
			}
		}
		return( filteredList.toArray( new IGiKbHostNode[0] ) );
	}

	@Override
	public IGiKbHostNode readRecByUDescrIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		String Description )
	{
		final String S_ProcName = "GiKbRamHostNode.readRecByUDescrIdx() ";
		IGiKbHostNode buff = readDerivedByUDescrIdx( Authorization,
			ClusterId,
			Description );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbHostNode.CLASS_CODE ) ) {
			return( (IGiKbHostNode)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbHostNode readRecByHostNameIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		String HostName )
	{
		final String S_ProcName = "GiKbRamHostNode.readRecByHostNameIdx() ";
		IGiKbHostNode buff = readDerivedByHostNameIdx( Authorization,
			ClusterId,
			HostName );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbHostNode.CLASS_CODE ) ) {
			return( (IGiKbHostNode)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbHostNode updateHostNode( IGiKbAuthorization Authorization,
		IGiKbHostNode iBuff )
	{
		GiKbBuffHostNode Buff = (GiKbBuffHostNode)ensureRec(iBuff);
		GiKbBuffHostNodePKey pkey = (GiKbBuffHostNodePKey)(schema.getGiKbBuffFactory().getFactoryHostNode().newPKey());
		pkey = (GiKbBuffHostNodePKey)Buff.getPKey();
		GiKbBuffHostNode existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateHostNode",
				"Existing record not found",
				"Existing record not found",
				"HostNode",
				"HostNode",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateHostNode",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffHostNodeByClusterIdxKey existingKeyClusterIdx = (GiKbBuffHostNodeByClusterIdxKey)schema.getGiKbBuffFactory().getFactoryHostNode().newByClusterIdxKey();
		existingKeyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		GiKbBuffHostNodeByClusterIdxKey newKeyClusterIdx = (GiKbBuffHostNodeByClusterIdxKey)schema.getGiKbBuffFactory().getFactoryHostNode().newByClusterIdxKey();
		newKeyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		GiKbBuffHostNodeByUDescrIdxKey existingKeyUDescrIdx = (GiKbBuffHostNodeByUDescrIdxKey)schema.getGiKbBuffFactory().getFactoryHostNode().newByUDescrIdxKey();
		existingKeyUDescrIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		existingKeyUDescrIdx.setRequiredDescription( existing.getRequiredDescription() );

		GiKbBuffHostNodeByUDescrIdxKey newKeyUDescrIdx = (GiKbBuffHostNodeByUDescrIdxKey)schema.getGiKbBuffFactory().getFactoryHostNode().newByUDescrIdxKey();
		newKeyUDescrIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		newKeyUDescrIdx.setRequiredDescription( Buff.getRequiredDescription() );

		GiKbBuffHostNodeByHostNameIdxKey existingKeyHostNameIdx = (GiKbBuffHostNodeByHostNameIdxKey)schema.getGiKbBuffFactory().getFactoryHostNode().newByHostNameIdxKey();
		existingKeyHostNameIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		existingKeyHostNameIdx.setRequiredHostName( existing.getRequiredHostName() );

		GiKbBuffHostNodeByHostNameIdxKey newKeyHostNameIdx = (GiKbBuffHostNodeByHostNameIdxKey)schema.getGiKbBuffFactory().getFactoryHostNode().newByHostNameIdxKey();
		newKeyHostNameIdx.setRequiredClusterId( Buff.getRequiredClusterId() );
		newKeyHostNameIdx.setRequiredHostName( Buff.getRequiredHostName() );

		// Check unique indexes

		if( ! existingKeyUDescrIdx.equals( newKeyUDescrIdx ) ) {
			if( dictByUDescrIdx.containsKey( newKeyUDescrIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateHostNode",
					"HostNodeUDescrIdx",
					"HostNodeUDescrIdx",
					newKeyUDescrIdx );
			}
		}

		if( ! existingKeyHostNameIdx.equals( newKeyHostNameIdx ) ) {
			if( dictByHostNameIdx.containsKey( newKeyHostNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateHostNode",
					"HostNodeUHostNameIdx",
					"HostNodeUHostNameIdx",
					newKeyHostNameIdx );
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
						"updateHostNode",
						"Container",
						"Container",
						"HostNodeCluster",
						"HostNodeCluster",
						"Cluster",
						"Cluster",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffHostNodePKey, GiKbBuffHostNode > subdict;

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
			subdict = new HashMap< GiKbBuffHostNodePKey, GiKbBuffHostNode >();
			dictByClusterIdx.put( newKeyClusterIdx, subdict );
		}
		subdict.put( pkey, Buff );

		dictByUDescrIdx.remove( existingKeyUDescrIdx );
		dictByUDescrIdx.put( newKeyUDescrIdx, Buff );

		dictByHostNameIdx.remove( existingKeyHostNameIdx );
		dictByHostNameIdx.put( newKeyHostNameIdx, Buff );

		return(Buff);
	}

	@Override
	public void deleteHostNode( IGiKbAuthorization Authorization,
		IGiKbHostNode iBuff )
	{
		final String S_ProcName = "GiKbRamHostNodeTable.deleteHostNode() ";
		GiKbBuffHostNode Buff = (GiKbBuffHostNode)ensureRec(iBuff);
		int classCode;
		GiKbBuffHostNodePKey pkey = (GiKbBuffHostNodePKey)(Buff.getPKey());
		GiKbBuffHostNode existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteHostNode",
				pkey );
		}
		GiKbBuffHostNodeByClusterIdxKey keyClusterIdx = (GiKbBuffHostNodeByClusterIdxKey)schema.getGiKbBuffFactory().getFactoryHostNode().newByClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		GiKbBuffHostNodeByUDescrIdxKey keyUDescrIdx = (GiKbBuffHostNodeByUDescrIdxKey)schema.getGiKbBuffFactory().getFactoryHostNode().newByUDescrIdxKey();
		keyUDescrIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyUDescrIdx.setRequiredDescription( existing.getRequiredDescription() );

		GiKbBuffHostNodeByHostNameIdxKey keyHostNameIdx = (GiKbBuffHostNodeByHostNameIdxKey)schema.getGiKbBuffFactory().getFactoryHostNode().newByHostNameIdxKey();
		keyHostNameIdx.setRequiredClusterId( existing.getRequiredClusterId() );
		keyHostNameIdx.setRequiredHostName( existing.getRequiredHostName() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< GiKbBuffHostNodePKey, GiKbBuffHostNode > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByClusterIdx.get( keyClusterIdx );
		subdict.remove( pkey );

		dictByUDescrIdx.remove( keyUDescrIdx );

		dictByHostNameIdx.remove( keyHostNameIdx );

	}
	@Override
	public void deleteHostNodeByIdIdx( IGiKbAuthorization Authorization,
		long ClusterId,
		long HostNodeId )
	{
		GiKbBuffHostNodePKey key = (GiKbBuffHostNodePKey)(schema.getGiKbBuffFactory().getFactoryHostNode().newPKey());
		key.setRequiredClusterId( ClusterId );
		key.setRequiredHostNodeId( HostNodeId );
		deleteHostNodeByIdIdx( Authorization, key );
	}

	@Override
	public void deleteHostNodeByIdIdx( IGiKbAuthorization Authorization,
		IGiKbHostNodePKey PKey )
	{
		GiKbBuffHostNodePKey key = (GiKbBuffHostNodePKey)(schema.getGiKbBuffFactory().getFactoryHostNode().newPKey());
		key.setRequiredClusterId( PKey.getRequiredClusterId() );
		key.setRequiredHostNodeId( PKey.getRequiredHostNodeId() );
		GiKbBuffHostNodePKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffHostNode cur;
		LinkedList<GiKbBuffHostNode> matchSet = new LinkedList<GiKbBuffHostNode>();
		Iterator<GiKbBuffHostNode> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffHostNode> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffHostNode)(schema.getTableHostNode().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredHostNodeId() ));
			deleteHostNode( Authorization, cur );
		}
	}

	@Override
	public void deleteHostNodeByClusterIdx( IGiKbAuthorization Authorization,
		long argClusterId )
	{
		GiKbBuffHostNodeByClusterIdxKey key = (GiKbBuffHostNodeByClusterIdxKey)schema.getGiKbBuffFactory().getFactoryHostNode().newByClusterIdxKey();
		key.setRequiredClusterId( argClusterId );
		deleteHostNodeByClusterIdx( Authorization, key );
	}

	@Override
	public void deleteHostNodeByClusterIdx( IGiKbAuthorization Authorization,
		IGiKbHostNodeByClusterIdxKey argKey )
	{
		GiKbBuffHostNode cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffHostNode> matchSet = new LinkedList<GiKbBuffHostNode>();
		Iterator<GiKbBuffHostNode> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffHostNode> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffHostNode)(schema.getTableHostNode().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredHostNodeId() ));
			deleteHostNode( Authorization, cur );
		}
	}

	@Override
	public void deleteHostNodeByUDescrIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		String argDescription )
	{
		GiKbBuffHostNodeByUDescrIdxKey key = (GiKbBuffHostNodeByUDescrIdxKey)schema.getGiKbBuffFactory().getFactoryHostNode().newByUDescrIdxKey();
		key.setRequiredClusterId( argClusterId );
		key.setRequiredDescription( argDescription );
		deleteHostNodeByUDescrIdx( Authorization, key );
	}

	@Override
	public void deleteHostNodeByUDescrIdx( IGiKbAuthorization Authorization,
		IGiKbHostNodeByUDescrIdxKey argKey )
	{
		GiKbBuffHostNode cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffHostNode> matchSet = new LinkedList<GiKbBuffHostNode>();
		Iterator<GiKbBuffHostNode> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffHostNode> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffHostNode)(schema.getTableHostNode().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredHostNodeId() ));
			deleteHostNode( Authorization, cur );
		}
	}

	@Override
	public void deleteHostNodeByHostNameIdx( IGiKbAuthorization Authorization,
		long argClusterId,
		String argHostName )
	{
		GiKbBuffHostNodeByHostNameIdxKey key = (GiKbBuffHostNodeByHostNameIdxKey)schema.getGiKbBuffFactory().getFactoryHostNode().newByHostNameIdxKey();
		key.setRequiredClusterId( argClusterId );
		key.setRequiredHostName( argHostName );
		deleteHostNodeByHostNameIdx( Authorization, key );
	}

	@Override
	public void deleteHostNodeByHostNameIdx( IGiKbAuthorization Authorization,
		IGiKbHostNodeByHostNameIdxKey argKey )
	{
		GiKbBuffHostNode cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffHostNode> matchSet = new LinkedList<GiKbBuffHostNode>();
		Iterator<GiKbBuffHostNode> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffHostNode> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffHostNode)(schema.getTableHostNode().readDerivedByIdIdx( Authorization,
				cur.getRequiredClusterId(),
				cur.getRequiredHostNodeId() ));
			deleteHostNode( Authorization, cur );
		}
	}
}

/*
 *	server.markhome.giai.v1_1.ycf - Guided Intelligence Architecture Implementation Yorkton Code Fractal 1.1.42
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *
 *	These files are part of the Guided Intelligence Architecture Implementation Project GiAI Yorkton Code Fractal 1.1.42 tool used to produce
 *	the data storage repositories that GiAI uses to track and manage world-state information.  The tool produces Java JDK 25 compatible source code
 *	with attention to the restrictions imposed by TeaVM to also produce support for JavaScript based clients.  This code base is a direct copy and refactor
 *	pass of the Alpha 20 202611290000 code that was released for Yorkton Code Fractal 2.13.42-alpha20-202611290000; only the names of the packages, directories,
 *	licensing, and virtually everything else has changed, but the essence of how the Fractal operates and provides its functionality is unchanged.  Once this version
 *	successfully runs the knowledge base and models for the GiAI 1.1 systems, Alpha 21 will be released based on this variant of the code, and the code under
 *	The github repository git://github.com/msobkow/server.markhome.giai.giaiycf will be decommissioned and no longer included in the line and source counts for
 *	the project.
 *
 *	The old 2.13 foundation library CFLib and its sub-packages becomes the foundation of the giai-v1_1-ycf-core Service interfaces and implementations; they are
 *	Licensed under the GNU Librery General Public License, Version 3.0 or later, or under a Commercial License purchased from Mark Stephen Sobkow by contacting
 *	him at mark.sobkow@gmai.com negotiating terms to cover your legal requirements for your product and tool development plans, arrange payment using Canadian
 *	legal currency transfer facilities, and receive your customized Commercial License granting permission to extend and enhance the GNU Library GPL 3.0 or
 *	later and GNU GPL 3.0 or later licensed code base.
 *
 *	Most other GiAI code is licensed under the GNU General Public License, Version 3.0 or later, or under a Commercial License purchesed from Mark Sobkow
 *	as described above, with the sole exception of the GiAISecure and GiAIInterNet Schema Definitions and their fractal and hand-written implementations,
 *	which are Licensed under the Apache 2.0 License, as they are used to form the foundations for code used to secure end development applications and systems
 *	according to national and local security considerations, and to access the InterNet according to any security restrictions required by the duly elected
 *	government of the nation in question and the implementation of the security considerations.
 *
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application
 *	source code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or
 *	if you violate International or Canadian Legal Restrictions on Software Development and Deployment.
 *
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian
 *	Application Source Code Development, Deployment, and Distribution.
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
 *	You may obtain a copy of the Open Source Licenses supported at:
 *
    http://gnu.org/
    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen
 *	Sobkow for a commercial license at mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: Apache-2.0-or-later
 *	SPDX-License-Identifier: LGPL-3.0-or-later
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.ycf.fcgenkbram;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binary.Base64;
import org.msscf.msscf.v2_13.cflib.CFLib.*;
import org.msscf.msscf.v2_13.cflib.CFLib.xml.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKb.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKbObj.*;
import org.msscf.msscf.v2_13.cfcore.CFGenKbObj.*;

/*
 *	CFGenKbRamSysClusterTable in-memory RAM DbIO implementation
 *	for SysCluster.
 */
public class CFGenKbRamSysClusterTable
	implements ICFGenKbSysClusterTable
{
	private ICFGenKbSchema schema;
	private Map< CFGenKbSysClusterPKey,
				CFGenKbSysClusterBuff > dictByPKey
		= new HashMap< CFGenKbSysClusterPKey,
				CFGenKbSysClusterBuff >();
	private Map< CFGenKbSysClusterByClusterIdxKey,
				Map< CFGenKbSysClusterPKey,
					CFGenKbSysClusterBuff >> dictByClusterIdx
		= new HashMap< CFGenKbSysClusterByClusterIdxKey,
				Map< CFGenKbSysClusterPKey,
					CFGenKbSysClusterBuff >>();

	public CFGenKbRamSysClusterTable( ICFGenKbSchema argSchema ) {
		schema = argSchema;
	}

	public void createSysCluster( CFGenKbAuthorization Authorization,
		CFGenKbSysClusterBuff Buff )
	{
		final String S_ProcName = "createSysCluster";
		CFGenKbSysClusterPKey pkey = schema.getFactorySysCluster().newPKey();
		pkey.setRequiredSingletonId( Buff.getRequiredSingletonId() );
		Buff.setRequiredSingletonId( pkey.getRequiredSingletonId() );
		CFGenKbSysClusterByClusterIdxKey keyClusterIdx = schema.getFactorySysCluster().newClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFLibPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableCluster().readDerivedByIdIdx( Authorization,
						Buff.getRequiredClusterId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"SysClusterCluster",
						"Cluster",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< CFGenKbSysClusterPKey, CFGenKbSysClusterBuff > subdictClusterIdx;
		if( dictByClusterIdx.containsKey( keyClusterIdx ) ) {
			subdictClusterIdx = dictByClusterIdx.get( keyClusterIdx );
		}
		else {
			subdictClusterIdx = new HashMap< CFGenKbSysClusterPKey, CFGenKbSysClusterBuff >();
			dictByClusterIdx.put( keyClusterIdx, subdictClusterIdx );
		}
		subdictClusterIdx.put( pkey, Buff );

	}

	public CFGenKbSysClusterBuff readDerived( CFGenKbAuthorization Authorization,
		CFGenKbSysClusterPKey PKey )
	{
		final String S_ProcName = "CFGenKbRamSysCluster.readDerived";
		CFGenKbSysClusterPKey key = schema.getFactorySysCluster().newPKey();
		key.setRequiredSingletonId( PKey.getRequiredSingletonId() );
		CFGenKbSysClusterBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbSysClusterBuff lockDerived( CFGenKbAuthorization Authorization,
		CFGenKbSysClusterPKey PKey )
	{
		final String S_ProcName = "CFGenKbRamSysCluster.readDerived";
		CFGenKbSysClusterPKey key = schema.getFactorySysCluster().newPKey();
		key.setRequiredSingletonId( PKey.getRequiredSingletonId() );
		CFGenKbSysClusterBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbSysClusterBuff[] readAllDerived( CFGenKbAuthorization Authorization ) {
		final String S_ProcName = "CFGenKbRamSysCluster.readAllDerived";
		CFGenKbSysClusterBuff[] retList = new CFGenKbSysClusterBuff[ dictByPKey.values().size() ];
		Iterator< CFGenKbSysClusterBuff > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	public CFGenKbSysClusterBuff[] readDerivedByClusterIdx( CFGenKbAuthorization Authorization,
		long ClusterId )
	{
		final String S_ProcName = "CFGenKbRamSysCluster.readDerivedByClusterIdx";
		CFGenKbSysClusterByClusterIdxKey key = schema.getFactorySysCluster().newClusterIdxKey();
		key.setRequiredClusterId( ClusterId );

		CFGenKbSysClusterBuff[] recArray;
		if( dictByClusterIdx.containsKey( key ) ) {
			Map< CFGenKbSysClusterPKey, CFGenKbSysClusterBuff > subdictClusterIdx
				= dictByClusterIdx.get( key );
			recArray = new CFGenKbSysClusterBuff[ subdictClusterIdx.size() ];
			Iterator< CFGenKbSysClusterBuff > iter = subdictClusterIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< CFGenKbSysClusterPKey, CFGenKbSysClusterBuff > subdictClusterIdx
				= new HashMap< CFGenKbSysClusterPKey, CFGenKbSysClusterBuff >();
			dictByClusterIdx.put( key, subdictClusterIdx );
			recArray = new CFGenKbSysClusterBuff[0];
		}
		return( recArray );
	}

	public CFGenKbSysClusterBuff readDerivedByIdIdx( CFGenKbAuthorization Authorization,
		int SingletonId )
	{
		final String S_ProcName = "CFGenKbRamSysCluster.readDerivedByIdIdx() ";
		CFGenKbSysClusterPKey key = schema.getFactorySysCluster().newPKey();
		key.setRequiredSingletonId( SingletonId );

		CFGenKbSysClusterBuff buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbSysClusterBuff readBuff( CFGenKbAuthorization Authorization,
		CFGenKbSysClusterPKey PKey )
	{
		final String S_ProcName = "CFGenKbRamSysCluster.readBuff";
		CFGenKbSysClusterBuff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a90f" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbSysClusterBuff lockBuff( CFGenKbAuthorization Authorization,
		CFGenKbSysClusterPKey PKey )
	{
		final String S_ProcName = "lockBuff";
		CFGenKbSysClusterBuff buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( ! buff.getClassCode().equals( "a90f" ) ) ) {
			buff = null;
		}
		return( buff );
	}

	public CFGenKbSysClusterBuff[] readAllBuff( CFGenKbAuthorization Authorization )
	{
		final String S_ProcName = "CFGenKbRamSysCluster.readAllBuff";
		CFGenKbSysClusterBuff buff;
		ArrayList<CFGenKbSysClusterBuff> filteredList = new ArrayList<CFGenKbSysClusterBuff>();
		CFGenKbSysClusterBuff[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a90f" ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new CFGenKbSysClusterBuff[0] ) );
	}

	public CFGenKbSysClusterBuff readBuffByIdIdx( CFGenKbAuthorization Authorization,
		int SingletonId )
	{
		final String S_ProcName = "CFGenKbRamSysCluster.readBuffByIdIdx() ";
		CFGenKbSysClusterBuff buff = readDerivedByIdIdx( Authorization,
			SingletonId );
		if( ( buff != null ) && buff.getClassCode().equals( "a90f" ) ) {
			return( (CFGenKbSysClusterBuff)buff );
		}
		else {
			return( null );
		}
	}

	public CFGenKbSysClusterBuff[] readBuffByClusterIdx( CFGenKbAuthorization Authorization,
		long ClusterId )
	{
		final String S_ProcName = "CFGenKbRamSysCluster.readBuffByClusterIdx() ";
		CFGenKbSysClusterBuff buff;
		ArrayList<CFGenKbSysClusterBuff> filteredList = new ArrayList<CFGenKbSysClusterBuff>();
		CFGenKbSysClusterBuff[] buffList = readDerivedByClusterIdx( Authorization,
			ClusterId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && buff.getClassCode().equals( "a90f" ) ) {
				filteredList.add( (CFGenKbSysClusterBuff)buff );
			}
		}
		return( filteredList.toArray( new CFGenKbSysClusterBuff[0] ) );
	}

	public void updateSysCluster( CFGenKbAuthorization Authorization,
		CFGenKbSysClusterBuff Buff )
	{
		CFGenKbSysClusterPKey pkey = schema.getFactorySysCluster().newPKey();
		pkey.setRequiredSingletonId( Buff.getRequiredSingletonId() );
		CFGenKbSysClusterBuff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFLibStaleCacheDetectedException( getClass(),
				"updateSysCluster",
				"Existing record not found",
				"SysCluster",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFLibCollisionDetectedException( getClass(),
				"updateSysCluster",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		CFGenKbSysClusterByClusterIdxKey existingKeyClusterIdx = schema.getFactorySysCluster().newClusterIdxKey();
		existingKeyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		CFGenKbSysClusterByClusterIdxKey newKeyClusterIdx = schema.getFactorySysCluster().newClusterIdxKey();
		newKeyClusterIdx.setRequiredClusterId( Buff.getRequiredClusterId() );

		// Check unique indexes

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableCluster().readDerivedByIdIdx( Authorization,
						Buff.getRequiredClusterId() ) )
				{
					throw new CFLibUnresolvedRelationException( getClass(),
						"updateSysCluster",
						"Container",
						"SysClusterCluster",
						"Cluster",
						null );
				}
			}
		}

		// Update is valid

		Map< CFGenKbSysClusterPKey, CFGenKbSysClusterBuff > subdict;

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
			subdict = new HashMap< CFGenKbSysClusterPKey, CFGenKbSysClusterBuff >();
			dictByClusterIdx.put( newKeyClusterIdx, subdict );
		}
		subdict.put( pkey, Buff );

	}

	public void deleteSysCluster( CFGenKbAuthorization Authorization,
		CFGenKbSysClusterBuff Buff )
	{
		final String S_ProcName = "CFGenKbRamSysClusterTable.deleteSysCluster() ";
		String classCode;
		CFGenKbSysClusterPKey pkey = schema.getFactorySysCluster().newPKey();
		pkey.setRequiredSingletonId( Buff.getRequiredSingletonId() );
		CFGenKbSysClusterBuff existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFLibCollisionDetectedException( getClass(),
				"deleteSysCluster",
				pkey );
		}
		CFGenKbSysClusterByClusterIdxKey keyClusterIdx = schema.getFactorySysCluster().newClusterIdxKey();
		keyClusterIdx.setRequiredClusterId( existing.getRequiredClusterId() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< CFGenKbSysClusterPKey, CFGenKbSysClusterBuff > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByClusterIdx.get( keyClusterIdx );
		subdict.remove( pkey );

	}
	public void deleteSysClusterByIdIdx( CFGenKbAuthorization Authorization,
		int argSingletonId )
	{
		CFGenKbSysClusterPKey key = schema.getFactorySysCluster().newPKey();
		key.setRequiredSingletonId( argSingletonId );
		deleteSysClusterByIdIdx( Authorization, key );
	}

	public void deleteSysClusterByIdIdx( CFGenKbAuthorization Authorization,
		CFGenKbSysClusterPKey argKey )
	{
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		CFGenKbSysClusterBuff cur;
		LinkedList<CFGenKbSysClusterBuff> matchSet = new LinkedList<CFGenKbSysClusterBuff>();
		Iterator<CFGenKbSysClusterBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbSysClusterBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableSysCluster().readDerivedByIdIdx( Authorization,
				cur.getRequiredSingletonId() );
			deleteSysCluster( Authorization, cur );
		}
	}

	public void deleteSysClusterByClusterIdx( CFGenKbAuthorization Authorization,
		long argClusterId )
	{
		CFGenKbSysClusterByClusterIdxKey key = schema.getFactorySysCluster().newClusterIdxKey();
		key.setRequiredClusterId( argClusterId );
		deleteSysClusterByClusterIdx( Authorization, key );
	}

	public void deleteSysClusterByClusterIdx( CFGenKbAuthorization Authorization,
		CFGenKbSysClusterByClusterIdxKey argKey )
	{
		CFGenKbSysClusterBuff cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<CFGenKbSysClusterBuff> matchSet = new LinkedList<CFGenKbSysClusterBuff>();
		Iterator<CFGenKbSysClusterBuff> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<CFGenKbSysClusterBuff> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = schema.getTableSysCluster().readDerivedByIdIdx( Authorization,
				cur.getRequiredSingletonId() );
			deleteSysCluster( Authorization, cur );
		}
	}

	public void releasePreparedStatements() {
	}
}fcgenkbram;


// Description: Java 25 in-memory RAM DbIO implementation for GelSpread.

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
 *	GiKbRamGelSpreadTable in-memory RAM DbIO implementation
 *	for GelSpread.
 */
public class GiKbRamGelSpreadTable
	implements IGiKbGelSpreadTable
{
	private IGiKbSchema schema;
	private Map< IGiKbGelInstructionPKey,
				GiKbBuffGelSpread > dictByPKey
		= new HashMap< IGiKbGelInstructionPKey,
				GiKbBuffGelSpread >();
	private Map< GiKbBuffGelSpreadByBetweenIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelSpread >> dictByBetweenIdx
		= new HashMap< GiKbBuffGelSpreadByBetweenIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelSpread >>();
	private Map< GiKbBuffGelSpreadByBeforeIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelSpread >> dictByBeforeIdx
		= new HashMap< GiKbBuffGelSpreadByBeforeIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelSpread >>();
	private Map< GiKbBuffGelSpreadByFirstIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelSpread >> dictByFirstIdx
		= new HashMap< GiKbBuffGelSpreadByFirstIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelSpread >>();
	private Map< GiKbBuffGelSpreadByEachIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelSpread >> dictByEachIdx
		= new HashMap< GiKbBuffGelSpreadByEachIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelSpread >>();
	private Map< GiKbBuffGelSpreadByLastIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelSpread >> dictByLastIdx
		= new HashMap< GiKbBuffGelSpreadByLastIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelSpread >>();
	private Map< GiKbBuffGelSpreadByLoneIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelSpread >> dictByLoneIdx
		= new HashMap< GiKbBuffGelSpreadByLoneIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelSpread >>();
	private Map< GiKbBuffGelSpreadByEmptyIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelSpread >> dictByEmptyIdx
		= new HashMap< GiKbBuffGelSpreadByEmptyIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelSpread >>();

	public GiKbRamGelSpreadTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffGelInstruction ensureRec(IGiKbGelInstruction rec) {
		if (rec == null) {
			return( null );
		}
		else {
			return (((GiKbBuffGelInstructionFactoryService)(schema.getGiKbBuffFactory().getFactoryGelInstruction())).ensureRec(rec));
		}
	}

	@Override
	public IGiKbGelSpread createGelSpread( IGiKbAuthorization Authorization,
		IGiKbGelSpread iBuff )
	{
		final String S_ProcName = "createGelSpread";
		
		GiKbBuffGelSpread Buff = (GiKbBuffGelSpread)(schema.getTableGelInstruction().createGelInstruction( Authorization,
			iBuff ));
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		pkey = (GiKbBuffGelInstructionPKey)Buff.getPKey();
		GiKbBuffGelSpreadByBetweenIdxKey keyBetweenIdx = (GiKbBuffGelSpreadByBetweenIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByBetweenIdxKey();
		keyBetweenIdx.setOptionalExpandBetween( Buff.getOptionalExpandBetween() );

		GiKbBuffGelSpreadByBeforeIdxKey keyBeforeIdx = (GiKbBuffGelSpreadByBeforeIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByBeforeIdxKey();
		keyBeforeIdx.setOptionalExpandBefore( Buff.getOptionalExpandBefore() );

		GiKbBuffGelSpreadByFirstIdxKey keyFirstIdx = (GiKbBuffGelSpreadByFirstIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByFirstIdxKey();
		keyFirstIdx.setOptionalExpandFirst( Buff.getOptionalExpandFirst() );

		GiKbBuffGelSpreadByEachIdxKey keyEachIdx = (GiKbBuffGelSpreadByEachIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByEachIdxKey();
		keyEachIdx.setRequiredExpandEach( Buff.getRequiredExpandEach() );

		GiKbBuffGelSpreadByLastIdxKey keyLastIdx = (GiKbBuffGelSpreadByLastIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByLastIdxKey();
		keyLastIdx.setOptionalExpandLast( Buff.getOptionalExpandLast() );

		GiKbBuffGelSpreadByLoneIdxKey keyLoneIdx = (GiKbBuffGelSpreadByLoneIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByLoneIdxKey();
		keyLoneIdx.setOptionalExpandLone( Buff.getOptionalExpandLone() );

		GiKbBuffGelSpreadByEmptyIdxKey keyEmptyIdx = (GiKbBuffGelSpreadByEmptyIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByEmptyIdxKey();
		keyEmptyIdx.setOptionalExpandEmpty( Buff.getOptionalExpandEmpty() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			allNull = false;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableGelInstruction().readDerivedByPIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredGelCacheId(),
						Buff.getRequiredGelInstId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"GelInstruction",
						"GelInstruction",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread > subdictBetweenIdx;
		if( dictByBetweenIdx.containsKey( keyBetweenIdx ) ) {
			subdictBetweenIdx = dictByBetweenIdx.get( keyBetweenIdx );
		}
		else {
			subdictBetweenIdx = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread >();
			dictByBetweenIdx.put( keyBetweenIdx, subdictBetweenIdx );
		}
		subdictBetweenIdx.put( pkey, Buff );

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread > subdictBeforeIdx;
		if( dictByBeforeIdx.containsKey( keyBeforeIdx ) ) {
			subdictBeforeIdx = dictByBeforeIdx.get( keyBeforeIdx );
		}
		else {
			subdictBeforeIdx = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread >();
			dictByBeforeIdx.put( keyBeforeIdx, subdictBeforeIdx );
		}
		subdictBeforeIdx.put( pkey, Buff );

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread > subdictFirstIdx;
		if( dictByFirstIdx.containsKey( keyFirstIdx ) ) {
			subdictFirstIdx = dictByFirstIdx.get( keyFirstIdx );
		}
		else {
			subdictFirstIdx = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread >();
			dictByFirstIdx.put( keyFirstIdx, subdictFirstIdx );
		}
		subdictFirstIdx.put( pkey, Buff );

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread > subdictEachIdx;
		if( dictByEachIdx.containsKey( keyEachIdx ) ) {
			subdictEachIdx = dictByEachIdx.get( keyEachIdx );
		}
		else {
			subdictEachIdx = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread >();
			dictByEachIdx.put( keyEachIdx, subdictEachIdx );
		}
		subdictEachIdx.put( pkey, Buff );

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread > subdictLastIdx;
		if( dictByLastIdx.containsKey( keyLastIdx ) ) {
			subdictLastIdx = dictByLastIdx.get( keyLastIdx );
		}
		else {
			subdictLastIdx = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread >();
			dictByLastIdx.put( keyLastIdx, subdictLastIdx );
		}
		subdictLastIdx.put( pkey, Buff );

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread > subdictLoneIdx;
		if( dictByLoneIdx.containsKey( keyLoneIdx ) ) {
			subdictLoneIdx = dictByLoneIdx.get( keyLoneIdx );
		}
		else {
			subdictLoneIdx = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread >();
			dictByLoneIdx.put( keyLoneIdx, subdictLoneIdx );
		}
		subdictLoneIdx.put( pkey, Buff );

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread > subdictEmptyIdx;
		if( dictByEmptyIdx.containsKey( keyEmptyIdx ) ) {
			subdictEmptyIdx = dictByEmptyIdx.get( keyEmptyIdx );
		}
		else {
			subdictEmptyIdx = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread >();
			dictByEmptyIdx.put( keyEmptyIdx, subdictEmptyIdx );
		}
		subdictEmptyIdx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbGelSpread.CLASS_CODE) {
				GiKbBuffGelSpread retbuff = ((GiKbBuffGelSpread)(schema.getGiKbBuffFactory().getFactoryGelSpread().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbGelSpread readDerived( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		{	$implCommaIJavaOptAtomType$ testTenantId = TenantId;
			if (testTenantId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testGelCacheId = GelCacheId;
			if (testGelCacheId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testGelInstId = GelInstId;
			if (testGelInstId == null) {
				return( null );
			}
		}
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		return( readDerived( Authorization, key ) );
	}

	public IGiKbGelSpread readDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelSpread.readDerived";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		IGiKbGelSpread buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelSpread lockDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelSpread.lockDerived";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		IGiKbGelSpread buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelSpread[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamGelSpread.readAllDerived";
		IGiKbGelSpread[] retList = new IGiKbGelSpread[ dictByPKey.values().size() ];
		Iterator< GiKbBuffGelSpread > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbGelSpread[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readDerivedByTenantIdx";
		IGiKbGelInstruction buffList[] = schema.getTableGelInstruction().readDerivedByTenantIdx( Authorization,
			TenantId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGelInstruction buff;
			ArrayList<IGiKbGelSpread> filteredList = new ArrayList<IGiKbGelSpread>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelSpread ) ) {
					filteredList.add( (IGiKbGelSpread)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelSpread[0] ) );
		}
	}

	@Override
	public IGiKbGelSpread[] readDerivedByGelCacheIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readDerivedByGelCacheIdx";
		IGiKbGelInstruction buffList[] = schema.getTableGelInstruction().readDerivedByGelCacheIdx( Authorization,
			TenantId,
			GelCacheId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGelInstruction buff;
			ArrayList<IGiKbGelSpread> filteredList = new ArrayList<IGiKbGelSpread>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelSpread ) ) {
					filteredList.add( (IGiKbGelSpread)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelSpread[0] ) );
		}
	}

	@Override
	public IGiKbGelSpread[] readDerivedByChainIdx( IGiKbAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readDerivedByChainIdx";
		IGiKbGelInstruction buffList[] = schema.getTableGelInstruction().readDerivedByChainIdx( Authorization,
			ChainInstTenantId,
			ChainInstGelCacheId,
			ChainInstGelInstId );
		if( buffList == null ) {
			return( null );
		}
		else {
			IGiKbGelInstruction buff;
			ArrayList<IGiKbGelSpread> filteredList = new ArrayList<IGiKbGelSpread>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelSpread ) ) {
					filteredList.add( (IGiKbGelSpread)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelSpread[0] ) );
		}
	}

	@Override
	public IGiKbGelSpread[] readDerivedByBetweenIdx( IGiKbAuthorization Authorization,
		String ExpandBetween )
	{
		final String S_ProcName = "GiKbRamGelSpread.readDerivedByBetweenIdx";
		GiKbBuffGelSpreadByBetweenIdxKey key = (GiKbBuffGelSpreadByBetweenIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByBetweenIdxKey();

		key.setOptionalExpandBetween( ExpandBetween );
		IGiKbGelSpread[] recArray;
		if( dictByBetweenIdx.containsKey( key ) ) {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread > subdictBetweenIdx
				= dictByBetweenIdx.get( key );
			recArray = new IGiKbGelSpread[ subdictBetweenIdx.size() ];
			Iterator< GiKbBuffGelSpread > iter = subdictBetweenIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread > subdictBetweenIdx
				= new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread >();
			dictByBetweenIdx.put( key, subdictBetweenIdx );
			recArray = new IGiKbGelSpread[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelSpread[] readDerivedByBeforeIdx( IGiKbAuthorization Authorization,
		String ExpandBefore )
	{
		final String S_ProcName = "GiKbRamGelSpread.readDerivedByBeforeIdx";
		GiKbBuffGelSpreadByBeforeIdxKey key = (GiKbBuffGelSpreadByBeforeIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByBeforeIdxKey();

		key.setOptionalExpandBefore( ExpandBefore );
		IGiKbGelSpread[] recArray;
		if( dictByBeforeIdx.containsKey( key ) ) {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread > subdictBeforeIdx
				= dictByBeforeIdx.get( key );
			recArray = new IGiKbGelSpread[ subdictBeforeIdx.size() ];
			Iterator< GiKbBuffGelSpread > iter = subdictBeforeIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread > subdictBeforeIdx
				= new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread >();
			dictByBeforeIdx.put( key, subdictBeforeIdx );
			recArray = new IGiKbGelSpread[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelSpread[] readDerivedByFirstIdx( IGiKbAuthorization Authorization,
		String ExpandFirst )
	{
		final String S_ProcName = "GiKbRamGelSpread.readDerivedByFirstIdx";
		GiKbBuffGelSpreadByFirstIdxKey key = (GiKbBuffGelSpreadByFirstIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByFirstIdxKey();

		key.setOptionalExpandFirst( ExpandFirst );
		IGiKbGelSpread[] recArray;
		if( dictByFirstIdx.containsKey( key ) ) {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread > subdictFirstIdx
				= dictByFirstIdx.get( key );
			recArray = new IGiKbGelSpread[ subdictFirstIdx.size() ];
			Iterator< GiKbBuffGelSpread > iter = subdictFirstIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread > subdictFirstIdx
				= new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread >();
			dictByFirstIdx.put( key, subdictFirstIdx );
			recArray = new IGiKbGelSpread[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelSpread[] readDerivedByEachIdx( IGiKbAuthorization Authorization,
		String ExpandEach )
	{
		final String S_ProcName = "GiKbRamGelSpread.readDerivedByEachIdx";
		GiKbBuffGelSpreadByEachIdxKey key = (GiKbBuffGelSpreadByEachIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByEachIdxKey();

		key.setRequiredExpandEach( ExpandEach );
		IGiKbGelSpread[] recArray;
		if( dictByEachIdx.containsKey( key ) ) {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread > subdictEachIdx
				= dictByEachIdx.get( key );
			recArray = new IGiKbGelSpread[ subdictEachIdx.size() ];
			Iterator< GiKbBuffGelSpread > iter = subdictEachIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread > subdictEachIdx
				= new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread >();
			dictByEachIdx.put( key, subdictEachIdx );
			recArray = new IGiKbGelSpread[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelSpread[] readDerivedByLastIdx( IGiKbAuthorization Authorization,
		String ExpandLast )
	{
		final String S_ProcName = "GiKbRamGelSpread.readDerivedByLastIdx";
		GiKbBuffGelSpreadByLastIdxKey key = (GiKbBuffGelSpreadByLastIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByLastIdxKey();

		key.setOptionalExpandLast( ExpandLast );
		IGiKbGelSpread[] recArray;
		if( dictByLastIdx.containsKey( key ) ) {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread > subdictLastIdx
				= dictByLastIdx.get( key );
			recArray = new IGiKbGelSpread[ subdictLastIdx.size() ];
			Iterator< GiKbBuffGelSpread > iter = subdictLastIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread > subdictLastIdx
				= new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread >();
			dictByLastIdx.put( key, subdictLastIdx );
			recArray = new IGiKbGelSpread[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelSpread[] readDerivedByLoneIdx( IGiKbAuthorization Authorization,
		String ExpandLone )
	{
		final String S_ProcName = "GiKbRamGelSpread.readDerivedByLoneIdx";
		GiKbBuffGelSpreadByLoneIdxKey key = (GiKbBuffGelSpreadByLoneIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByLoneIdxKey();

		key.setOptionalExpandLone( ExpandLone );
		IGiKbGelSpread[] recArray;
		if( dictByLoneIdx.containsKey( key ) ) {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread > subdictLoneIdx
				= dictByLoneIdx.get( key );
			recArray = new IGiKbGelSpread[ subdictLoneIdx.size() ];
			Iterator< GiKbBuffGelSpread > iter = subdictLoneIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread > subdictLoneIdx
				= new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread >();
			dictByLoneIdx.put( key, subdictLoneIdx );
			recArray = new IGiKbGelSpread[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelSpread[] readDerivedByEmptyIdx( IGiKbAuthorization Authorization,
		String ExpandEmpty )
	{
		final String S_ProcName = "GiKbRamGelSpread.readDerivedByEmptyIdx";
		GiKbBuffGelSpreadByEmptyIdxKey key = (GiKbBuffGelSpreadByEmptyIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByEmptyIdxKey();

		key.setOptionalExpandEmpty( ExpandEmpty );
		IGiKbGelSpread[] recArray;
		if( dictByEmptyIdx.containsKey( key ) ) {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread > subdictEmptyIdx
				= dictByEmptyIdx.get( key );
			recArray = new IGiKbGelSpread[ subdictEmptyIdx.size() ];
			Iterator< GiKbBuffGelSpread > iter = subdictEmptyIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread > subdictEmptyIdx
				= new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread >();
			dictByEmptyIdx.put( key, subdictEmptyIdx );
			recArray = new IGiKbGelSpread[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelSpread readDerivedByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readDerivedByPIdx() ";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		IGiKbGelSpread buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelSpread readRec( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		return( readRec( Authorization, key ) );
	}

	@Override
	public IGiKbGelSpread readRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelSpread.readRec";
		IGiKbGelSpread buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGelSpread.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelSpread lockRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbGelSpread buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGelSpread.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelSpread[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamGelSpread.readAllRec";
		IGiKbGelSpread buff;
		ArrayList<IGiKbGelSpread> filteredList = new ArrayList<IGiKbGelSpread>();
		IGiKbGelSpread[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelSpread.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelSpread[0] ) );
	}

	@Override
	public IGiKbGelSpread readRecByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByPIdx() ";
		IGiKbGelSpread buff = readDerivedByPIdx( Authorization,
			TenantId,
			GelCacheId,
			GelInstId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
			return( (IGiKbGelSpread)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGelSpread[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByTenantIdx() ";
		IGiKbGelSpread buff;
		ArrayList<IGiKbGelSpread> filteredList = new ArrayList<IGiKbGelSpread>();
		IGiKbGelSpread[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelSpread)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelSpread[0] ) );
	}

	@Override
	public IGiKbGelSpread[] readRecByGelCacheIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByGelCacheIdx() ";
		IGiKbGelSpread buff;
		ArrayList<IGiKbGelSpread> filteredList = new ArrayList<IGiKbGelSpread>();
		IGiKbGelSpread[] buffList = readDerivedByGelCacheIdx( Authorization,
			TenantId,
			GelCacheId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelSpread)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelSpread[0] ) );
	}

	@Override
	public IGiKbGelSpread[] readRecByChainIdx( IGiKbAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByChainIdx() ";
		IGiKbGelSpread buff;
		ArrayList<IGiKbGelSpread> filteredList = new ArrayList<IGiKbGelSpread>();
		IGiKbGelSpread[] buffList = readDerivedByChainIdx( Authorization,
			ChainInstTenantId,
			ChainInstGelCacheId,
			ChainInstGelInstId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelSpread)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelSpread[0] ) );
	}

	@Override
	public IGiKbGelSpread[] readRecByBetweenIdx( IGiKbAuthorization Authorization,
		String ExpandBetween )
	{
		final String S_ProcName = "GiKbRamGelSpread.readRecByBetweenIdx() ";
		IGiKbGelSpread buff;
		ArrayList<IGiKbGelSpread> filteredList = new ArrayList<IGiKbGelSpread>();
		IGiKbGelSpread[] buffList = readDerivedByBetweenIdx( Authorization,
			ExpandBetween );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelSpread.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelSpread)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelSpread[0] ) );
	}

	@Override
	public IGiKbGelSpread[] readRecByBeforeIdx( IGiKbAuthorization Authorization,
		String ExpandBefore )
	{
		final String S_ProcName = "GiKbRamGelSpread.readRecByBeforeIdx() ";
		IGiKbGelSpread buff;
		ArrayList<IGiKbGelSpread> filteredList = new ArrayList<IGiKbGelSpread>();
		IGiKbGelSpread[] buffList = readDerivedByBeforeIdx( Authorization,
			ExpandBefore );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelSpread.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelSpread)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelSpread[0] ) );
	}

	@Override
	public IGiKbGelSpread[] readRecByFirstIdx( IGiKbAuthorization Authorization,
		String ExpandFirst )
	{
		final String S_ProcName = "GiKbRamGelSpread.readRecByFirstIdx() ";
		IGiKbGelSpread buff;
		ArrayList<IGiKbGelSpread> filteredList = new ArrayList<IGiKbGelSpread>();
		IGiKbGelSpread[] buffList = readDerivedByFirstIdx( Authorization,
			ExpandFirst );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelSpread.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelSpread)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelSpread[0] ) );
	}

	@Override
	public IGiKbGelSpread[] readRecByEachIdx( IGiKbAuthorization Authorization,
		String ExpandEach )
	{
		final String S_ProcName = "GiKbRamGelSpread.readRecByEachIdx() ";
		IGiKbGelSpread buff;
		ArrayList<IGiKbGelSpread> filteredList = new ArrayList<IGiKbGelSpread>();
		IGiKbGelSpread[] buffList = readDerivedByEachIdx( Authorization,
			ExpandEach );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelSpread.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelSpread)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelSpread[0] ) );
	}

	@Override
	public IGiKbGelSpread[] readRecByLastIdx( IGiKbAuthorization Authorization,
		String ExpandLast )
	{
		final String S_ProcName = "GiKbRamGelSpread.readRecByLastIdx() ";
		IGiKbGelSpread buff;
		ArrayList<IGiKbGelSpread> filteredList = new ArrayList<IGiKbGelSpread>();
		IGiKbGelSpread[] buffList = readDerivedByLastIdx( Authorization,
			ExpandLast );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelSpread.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelSpread)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelSpread[0] ) );
	}

	@Override
	public IGiKbGelSpread[] readRecByLoneIdx( IGiKbAuthorization Authorization,
		String ExpandLone )
	{
		final String S_ProcName = "GiKbRamGelSpread.readRecByLoneIdx() ";
		IGiKbGelSpread buff;
		ArrayList<IGiKbGelSpread> filteredList = new ArrayList<IGiKbGelSpread>();
		IGiKbGelSpread[] buffList = readDerivedByLoneIdx( Authorization,
			ExpandLone );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelSpread.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelSpread)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelSpread[0] ) );
	}

	@Override
	public IGiKbGelSpread[] readRecByEmptyIdx( IGiKbAuthorization Authorization,
		String ExpandEmpty )
	{
		final String S_ProcName = "GiKbRamGelSpread.readRecByEmptyIdx() ";
		IGiKbGelSpread buff;
		ArrayList<IGiKbGelSpread> filteredList = new ArrayList<IGiKbGelSpread>();
		IGiKbGelSpread[] buffList = readDerivedByEmptyIdx( Authorization,
			ExpandEmpty );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelSpread.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelSpread)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelSpread[0] ) );
	}

	@Override
	public IGiKbGelSpread updateGelSpread( IGiKbAuthorization Authorization,
		IGiKbGelSpread iBuff )
	{
		GiKbBuffGelSpread Buff = (GiKbBuffGelSpread)(schema.getTableGelInstruction().updateGelInstruction( Authorization,	iBuff ));
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		pkey = (GiKbBuffGelInstructionPKey)Buff.getPKey();
		GiKbBuffGelSpread existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateGelSpread",
				"Existing record not found",
				"Existing record not found",
				"GelSpread",
				"GelSpread",
				pkey );
		}
		GiKbBuffGelSpreadByBetweenIdxKey existingKeyBetweenIdx = (GiKbBuffGelSpreadByBetweenIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByBetweenIdxKey();
		existingKeyBetweenIdx.setOptionalExpandBetween( existing.getOptionalExpandBetween() );

		GiKbBuffGelSpreadByBetweenIdxKey newKeyBetweenIdx = (GiKbBuffGelSpreadByBetweenIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByBetweenIdxKey();
		newKeyBetweenIdx.setOptionalExpandBetween( Buff.getOptionalExpandBetween() );

		GiKbBuffGelSpreadByBeforeIdxKey existingKeyBeforeIdx = (GiKbBuffGelSpreadByBeforeIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByBeforeIdxKey();
		existingKeyBeforeIdx.setOptionalExpandBefore( existing.getOptionalExpandBefore() );

		GiKbBuffGelSpreadByBeforeIdxKey newKeyBeforeIdx = (GiKbBuffGelSpreadByBeforeIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByBeforeIdxKey();
		newKeyBeforeIdx.setOptionalExpandBefore( Buff.getOptionalExpandBefore() );

		GiKbBuffGelSpreadByFirstIdxKey existingKeyFirstIdx = (GiKbBuffGelSpreadByFirstIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByFirstIdxKey();
		existingKeyFirstIdx.setOptionalExpandFirst( existing.getOptionalExpandFirst() );

		GiKbBuffGelSpreadByFirstIdxKey newKeyFirstIdx = (GiKbBuffGelSpreadByFirstIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByFirstIdxKey();
		newKeyFirstIdx.setOptionalExpandFirst( Buff.getOptionalExpandFirst() );

		GiKbBuffGelSpreadByEachIdxKey existingKeyEachIdx = (GiKbBuffGelSpreadByEachIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByEachIdxKey();
		existingKeyEachIdx.setRequiredExpandEach( existing.getRequiredExpandEach() );

		GiKbBuffGelSpreadByEachIdxKey newKeyEachIdx = (GiKbBuffGelSpreadByEachIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByEachIdxKey();
		newKeyEachIdx.setRequiredExpandEach( Buff.getRequiredExpandEach() );

		GiKbBuffGelSpreadByLastIdxKey existingKeyLastIdx = (GiKbBuffGelSpreadByLastIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByLastIdxKey();
		existingKeyLastIdx.setOptionalExpandLast( existing.getOptionalExpandLast() );

		GiKbBuffGelSpreadByLastIdxKey newKeyLastIdx = (GiKbBuffGelSpreadByLastIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByLastIdxKey();
		newKeyLastIdx.setOptionalExpandLast( Buff.getOptionalExpandLast() );

		GiKbBuffGelSpreadByLoneIdxKey existingKeyLoneIdx = (GiKbBuffGelSpreadByLoneIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByLoneIdxKey();
		existingKeyLoneIdx.setOptionalExpandLone( existing.getOptionalExpandLone() );

		GiKbBuffGelSpreadByLoneIdxKey newKeyLoneIdx = (GiKbBuffGelSpreadByLoneIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByLoneIdxKey();
		newKeyLoneIdx.setOptionalExpandLone( Buff.getOptionalExpandLone() );

		GiKbBuffGelSpreadByEmptyIdxKey existingKeyEmptyIdx = (GiKbBuffGelSpreadByEmptyIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByEmptyIdxKey();
		existingKeyEmptyIdx.setOptionalExpandEmpty( existing.getOptionalExpandEmpty() );

		GiKbBuffGelSpreadByEmptyIdxKey newKeyEmptyIdx = (GiKbBuffGelSpreadByEmptyIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByEmptyIdxKey();
		newKeyEmptyIdx.setOptionalExpandEmpty( Buff.getOptionalExpandEmpty() );

		// Check unique indexes

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableGelInstruction().readDerivedByPIdx( Authorization,
						Buff.getRequiredTenantId(),
						Buff.getRequiredGelCacheId(),
						Buff.getRequiredGelInstId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateGelSpread",
						"Superclass",
						"Superclass",
						"SuperClass",
						"SuperClass",
						"GelInstruction",
						"GelInstruction",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByBetweenIdx.get( existingKeyBetweenIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByBetweenIdx.containsKey( newKeyBetweenIdx ) ) {
			subdict = dictByBetweenIdx.get( newKeyBetweenIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread >();
			dictByBetweenIdx.put( newKeyBetweenIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByBeforeIdx.get( existingKeyBeforeIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByBeforeIdx.containsKey( newKeyBeforeIdx ) ) {
			subdict = dictByBeforeIdx.get( newKeyBeforeIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread >();
			dictByBeforeIdx.put( newKeyBeforeIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByFirstIdx.get( existingKeyFirstIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByFirstIdx.containsKey( newKeyFirstIdx ) ) {
			subdict = dictByFirstIdx.get( newKeyFirstIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread >();
			dictByFirstIdx.put( newKeyFirstIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByEachIdx.get( existingKeyEachIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByEachIdx.containsKey( newKeyEachIdx ) ) {
			subdict = dictByEachIdx.get( newKeyEachIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread >();
			dictByEachIdx.put( newKeyEachIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByLastIdx.get( existingKeyLastIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByLastIdx.containsKey( newKeyLastIdx ) ) {
			subdict = dictByLastIdx.get( newKeyLastIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread >();
			dictByLastIdx.put( newKeyLastIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByLoneIdx.get( existingKeyLoneIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByLoneIdx.containsKey( newKeyLoneIdx ) ) {
			subdict = dictByLoneIdx.get( newKeyLoneIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread >();
			dictByLoneIdx.put( newKeyLoneIdx, subdict );
		}
		subdict.put( pkey, Buff );

		subdict = dictByEmptyIdx.get( existingKeyEmptyIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByEmptyIdx.containsKey( newKeyEmptyIdx ) ) {
			subdict = dictByEmptyIdx.get( newKeyEmptyIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread >();
			dictByEmptyIdx.put( newKeyEmptyIdx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteGelSpread( IGiKbAuthorization Authorization,
		IGiKbGelSpread iBuff )
	{
		final String S_ProcName = "GiKbRamGelSpreadTable.deleteGelSpread() ";
		GiKbBuffGelSpread Buff = (GiKbBuffGelSpread)ensureRec(iBuff);
		int classCode;
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(Buff.getPKey());
		GiKbBuffGelSpread existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteGelSpread",
				pkey );
		}
		GiKbBuffGelSpreadByBetweenIdxKey keyBetweenIdx = (GiKbBuffGelSpreadByBetweenIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByBetweenIdxKey();
		keyBetweenIdx.setOptionalExpandBetween( existing.getOptionalExpandBetween() );

		GiKbBuffGelSpreadByBeforeIdxKey keyBeforeIdx = (GiKbBuffGelSpreadByBeforeIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByBeforeIdxKey();
		keyBeforeIdx.setOptionalExpandBefore( existing.getOptionalExpandBefore() );

		GiKbBuffGelSpreadByFirstIdxKey keyFirstIdx = (GiKbBuffGelSpreadByFirstIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByFirstIdxKey();
		keyFirstIdx.setOptionalExpandFirst( existing.getOptionalExpandFirst() );

		GiKbBuffGelSpreadByEachIdxKey keyEachIdx = (GiKbBuffGelSpreadByEachIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByEachIdxKey();
		keyEachIdx.setRequiredExpandEach( existing.getRequiredExpandEach() );

		GiKbBuffGelSpreadByLastIdxKey keyLastIdx = (GiKbBuffGelSpreadByLastIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByLastIdxKey();
		keyLastIdx.setOptionalExpandLast( existing.getOptionalExpandLast() );

		GiKbBuffGelSpreadByLoneIdxKey keyLoneIdx = (GiKbBuffGelSpreadByLoneIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByLoneIdxKey();
		keyLoneIdx.setOptionalExpandLone( existing.getOptionalExpandLone() );

		GiKbBuffGelSpreadByEmptyIdxKey keyEmptyIdx = (GiKbBuffGelSpreadByEmptyIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByEmptyIdxKey();
		keyEmptyIdx.setOptionalExpandEmpty( existing.getOptionalExpandEmpty() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelSpread > subdict;

		dictByPKey.remove( pkey );

		subdict = dictByBetweenIdx.get( keyBetweenIdx );
		subdict.remove( pkey );

		subdict = dictByBeforeIdx.get( keyBeforeIdx );
		subdict.remove( pkey );

		subdict = dictByFirstIdx.get( keyFirstIdx );
		subdict.remove( pkey );

		subdict = dictByEachIdx.get( keyEachIdx );
		subdict.remove( pkey );

		subdict = dictByLastIdx.get( keyLastIdx );
		subdict.remove( pkey );

		subdict = dictByLoneIdx.get( keyLoneIdx );
		subdict.remove( pkey );

		subdict = dictByEmptyIdx.get( keyEmptyIdx );
		subdict.remove( pkey );

		schema.getTableGelInstruction().deleteGelInstruction( Authorization,
			Buff );
	}
	@Override
	public void deleteGelSpreadByBetweenIdx( IGiKbAuthorization Authorization,
		String argExpandBetween )
	{
		GiKbBuffGelSpreadByBetweenIdxKey key = (GiKbBuffGelSpreadByBetweenIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByBetweenIdxKey();
		key.setOptionalExpandBetween( argExpandBetween );
		deleteGelSpreadByBetweenIdx( Authorization, key );
	}

	@Override
	public void deleteGelSpreadByBetweenIdx( IGiKbAuthorization Authorization,
		IGiKbGelSpreadByBetweenIdxKey argKey )
	{
		GiKbBuffGelSpread cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalExpandBetween() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelSpread> matchSet = new LinkedList<GiKbBuffGelSpread>();
		Iterator<GiKbBuffGelSpread> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelSpread> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelSpread)(schema.getTableGelSpread().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelSpread( Authorization, cur );
		}
	}

	@Override
	public void deleteGelSpreadByBeforeIdx( IGiKbAuthorization Authorization,
		String argExpandBefore )
	{
		GiKbBuffGelSpreadByBeforeIdxKey key = (GiKbBuffGelSpreadByBeforeIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByBeforeIdxKey();
		key.setOptionalExpandBefore( argExpandBefore );
		deleteGelSpreadByBeforeIdx( Authorization, key );
	}

	@Override
	public void deleteGelSpreadByBeforeIdx( IGiKbAuthorization Authorization,
		IGiKbGelSpreadByBeforeIdxKey argKey )
	{
		GiKbBuffGelSpread cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalExpandBefore() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelSpread> matchSet = new LinkedList<GiKbBuffGelSpread>();
		Iterator<GiKbBuffGelSpread> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelSpread> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelSpread)(schema.getTableGelSpread().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelSpread( Authorization, cur );
		}
	}

	@Override
	public void deleteGelSpreadByFirstIdx( IGiKbAuthorization Authorization,
		String argExpandFirst )
	{
		GiKbBuffGelSpreadByFirstIdxKey key = (GiKbBuffGelSpreadByFirstIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByFirstIdxKey();
		key.setOptionalExpandFirst( argExpandFirst );
		deleteGelSpreadByFirstIdx( Authorization, key );
	}

	@Override
	public void deleteGelSpreadByFirstIdx( IGiKbAuthorization Authorization,
		IGiKbGelSpreadByFirstIdxKey argKey )
	{
		GiKbBuffGelSpread cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalExpandFirst() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelSpread> matchSet = new LinkedList<GiKbBuffGelSpread>();
		Iterator<GiKbBuffGelSpread> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelSpread> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelSpread)(schema.getTableGelSpread().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelSpread( Authorization, cur );
		}
	}

	@Override
	public void deleteGelSpreadByEachIdx( IGiKbAuthorization Authorization,
		String argExpandEach )
	{
		GiKbBuffGelSpreadByEachIdxKey key = (GiKbBuffGelSpreadByEachIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByEachIdxKey();
		key.setRequiredExpandEach( argExpandEach );
		deleteGelSpreadByEachIdx( Authorization, key );
	}

	@Override
	public void deleteGelSpreadByEachIdx( IGiKbAuthorization Authorization,
		IGiKbGelSpreadByEachIdxKey argKey )
	{
		GiKbBuffGelSpread cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelSpread> matchSet = new LinkedList<GiKbBuffGelSpread>();
		Iterator<GiKbBuffGelSpread> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelSpread> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelSpread)(schema.getTableGelSpread().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelSpread( Authorization, cur );
		}
	}

	@Override
	public void deleteGelSpreadByLastIdx( IGiKbAuthorization Authorization,
		String argExpandLast )
	{
		GiKbBuffGelSpreadByLastIdxKey key = (GiKbBuffGelSpreadByLastIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByLastIdxKey();
		key.setOptionalExpandLast( argExpandLast );
		deleteGelSpreadByLastIdx( Authorization, key );
	}

	@Override
	public void deleteGelSpreadByLastIdx( IGiKbAuthorization Authorization,
		IGiKbGelSpreadByLastIdxKey argKey )
	{
		GiKbBuffGelSpread cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalExpandLast() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelSpread> matchSet = new LinkedList<GiKbBuffGelSpread>();
		Iterator<GiKbBuffGelSpread> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelSpread> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelSpread)(schema.getTableGelSpread().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelSpread( Authorization, cur );
		}
	}

	@Override
	public void deleteGelSpreadByLoneIdx( IGiKbAuthorization Authorization,
		String argExpandLone )
	{
		GiKbBuffGelSpreadByLoneIdxKey key = (GiKbBuffGelSpreadByLoneIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByLoneIdxKey();
		key.setOptionalExpandLone( argExpandLone );
		deleteGelSpreadByLoneIdx( Authorization, key );
	}

	@Override
	public void deleteGelSpreadByLoneIdx( IGiKbAuthorization Authorization,
		IGiKbGelSpreadByLoneIdxKey argKey )
	{
		GiKbBuffGelSpread cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalExpandLone() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelSpread> matchSet = new LinkedList<GiKbBuffGelSpread>();
		Iterator<GiKbBuffGelSpread> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelSpread> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelSpread)(schema.getTableGelSpread().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelSpread( Authorization, cur );
		}
	}

	@Override
	public void deleteGelSpreadByEmptyIdx( IGiKbAuthorization Authorization,
		String argExpandEmpty )
	{
		GiKbBuffGelSpreadByEmptyIdxKey key = (GiKbBuffGelSpreadByEmptyIdxKey)schema.getGiKbBuffFactory().getFactoryGelSpread().newByEmptyIdxKey();
		key.setOptionalExpandEmpty( argExpandEmpty );
		deleteGelSpreadByEmptyIdx( Authorization, key );
	}

	@Override
	public void deleteGelSpreadByEmptyIdx( IGiKbAuthorization Authorization,
		IGiKbGelSpreadByEmptyIdxKey argKey )
	{
		GiKbBuffGelSpread cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalExpandEmpty() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelSpread> matchSet = new LinkedList<GiKbBuffGelSpread>();
		Iterator<GiKbBuffGelSpread> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelSpread> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelSpread)(schema.getTableGelSpread().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelSpread( Authorization, cur );
		}
	}

	@Override
	public void deleteGelSpreadByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		deleteGelSpreadByPIdx( Authorization, key );
	}

	@Override
	public void deleteGelSpreadByPIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		GiKbBuffGelInstructionPKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffGelSpread cur;
		LinkedList<GiKbBuffGelSpread> matchSet = new LinkedList<GiKbBuffGelSpread>();
		Iterator<GiKbBuffGelSpread> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelSpread> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelSpread)(schema.getTableGelSpread().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelSpread( Authorization, cur );
		}
	}

	@Override
	public void deleteGelSpreadByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		GiKbBuffGelInstructionByTenantIdxKey key = (GiKbBuffGelInstructionByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteGelSpreadByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteGelSpreadByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByTenantIdxKey argKey )
	{
		GiKbBuffGelSpread cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelSpread> matchSet = new LinkedList<GiKbBuffGelSpread>();
		Iterator<GiKbBuffGelSpread> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelSpread> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelSpread)(schema.getTableGelSpread().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelSpread( Authorization, cur );
		}
	}

	@Override
	public void deleteGelSpreadByGelCacheIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		GiKbBuffGelInstructionByGelCacheIdxKey key = (GiKbBuffGelInstructionByGelCacheIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredGelCacheId( argGelCacheId );
		deleteGelSpreadByGelCacheIdx( Authorization, key );
	}

	@Override
	public void deleteGelSpreadByGelCacheIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByGelCacheIdxKey argKey )
	{
		GiKbBuffGelSpread cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelSpread> matchSet = new LinkedList<GiKbBuffGelSpread>();
		Iterator<GiKbBuffGelSpread> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelSpread> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelSpread)(schema.getTableGelSpread().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelSpread( Authorization, cur );
		}
	}

	@Override
	public void deleteGelSpreadByChainIdx( IGiKbAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId )
	{
		GiKbBuffGelInstructionByChainIdxKey key = (GiKbBuffGelInstructionByChainIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( argChainInstTenantId );
		key.setOptionalChainInstGelCacheId( argChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( argChainInstGelInstId );
		deleteGelSpreadByChainIdx( Authorization, key );
	}

	@Override
	public void deleteGelSpreadByChainIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByChainIdxKey argKey )
	{
		GiKbBuffGelSpread cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalChainInstTenantId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalChainInstGelCacheId() != null ) {
			anyNotNull = true;
		}
		if( argKey.getOptionalChainInstGelInstId() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelSpread> matchSet = new LinkedList<GiKbBuffGelSpread>();
		Iterator<GiKbBuffGelSpread> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelSpread> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelSpread)(schema.getTableGelSpread().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelSpread( Authorization, cur );
		}
	}
}

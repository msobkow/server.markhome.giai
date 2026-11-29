
// Description: Java 25 in-memory RAM DbIO implementation for GelIterator.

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
 *	GiKbRamGelIteratorTable in-memory RAM DbIO implementation
 *	for GelIterator.
 */
public class GiKbRamGelIteratorTable
	implements IGiKbGelIteratorTable
{
	private IGiKbSchema schema;
	private Map< IGiKbGelInstructionPKey,
				GiKbBuffGelIterator > dictByPKey
		= new HashMap< IGiKbGelInstructionPKey,
				GiKbBuffGelIterator >();
	private Map< GiKbBuffGelIteratorByBeforeIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelIterator >> dictByBeforeIdx
		= new HashMap< GiKbBuffGelIteratorByBeforeIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelIterator >>();
	private Map< GiKbBuffGelIteratorByFirstIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelIterator >> dictByFirstIdx
		= new HashMap< GiKbBuffGelIteratorByFirstIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelIterator >>();
	private Map< GiKbBuffGelIteratorByEachIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelIterator >> dictByEachIdx
		= new HashMap< GiKbBuffGelIteratorByEachIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelIterator >>();
	private Map< GiKbBuffGelIteratorByLastIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelIterator >> dictByLastIdx
		= new HashMap< GiKbBuffGelIteratorByLastIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelIterator >>();
	private Map< GiKbBuffGelIteratorByLoneIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelIterator >> dictByLoneIdx
		= new HashMap< GiKbBuffGelIteratorByLoneIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelIterator >>();
	private Map< GiKbBuffGelIteratorByEmptyIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelIterator >> dictByEmptyIdx
		= new HashMap< GiKbBuffGelIteratorByEmptyIdxKey,
				Map< GiKbBuffGelInstructionPKey,
					GiKbBuffGelIterator >>();

	public GiKbRamGelIteratorTable( IGiKbSchema argSchema ) {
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
	public IGiKbGelIterator createGelIterator( IGiKbAuthorization Authorization,
		IGiKbGelIterator iBuff )
	{
		final String S_ProcName = "createGelIterator";
		
		GiKbBuffGelIterator Buff = (GiKbBuffGelIterator)(schema.getTableGelInstruction().createGelInstruction( Authorization,
			iBuff ));
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		pkey = (GiKbBuffGelInstructionPKey)Buff.getPKey();
		GiKbBuffGelIteratorByBeforeIdxKey keyBeforeIdx = (GiKbBuffGelIteratorByBeforeIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByBeforeIdxKey();
		keyBeforeIdx.setOptionalExpandBefore( Buff.getOptionalExpandBefore() );

		GiKbBuffGelIteratorByFirstIdxKey keyFirstIdx = (GiKbBuffGelIteratorByFirstIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByFirstIdxKey();
		keyFirstIdx.setOptionalExpandFirst( Buff.getOptionalExpandFirst() );

		GiKbBuffGelIteratorByEachIdxKey keyEachIdx = (GiKbBuffGelIteratorByEachIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByEachIdxKey();
		keyEachIdx.setRequiredExpandEach( Buff.getRequiredExpandEach() );

		GiKbBuffGelIteratorByLastIdxKey keyLastIdx = (GiKbBuffGelIteratorByLastIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByLastIdxKey();
		keyLastIdx.setOptionalExpandLast( Buff.getOptionalExpandLast() );

		GiKbBuffGelIteratorByLoneIdxKey keyLoneIdx = (GiKbBuffGelIteratorByLoneIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByLoneIdxKey();
		keyLoneIdx.setOptionalExpandLone( Buff.getOptionalExpandLone() );

		GiKbBuffGelIteratorByEmptyIdxKey keyEmptyIdx = (GiKbBuffGelIteratorByEmptyIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByEmptyIdxKey();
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

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator > subdictBeforeIdx;
		if( dictByBeforeIdx.containsKey( keyBeforeIdx ) ) {
			subdictBeforeIdx = dictByBeforeIdx.get( keyBeforeIdx );
		}
		else {
			subdictBeforeIdx = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator >();
			dictByBeforeIdx.put( keyBeforeIdx, subdictBeforeIdx );
		}
		subdictBeforeIdx.put( pkey, Buff );

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator > subdictFirstIdx;
		if( dictByFirstIdx.containsKey( keyFirstIdx ) ) {
			subdictFirstIdx = dictByFirstIdx.get( keyFirstIdx );
		}
		else {
			subdictFirstIdx = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator >();
			dictByFirstIdx.put( keyFirstIdx, subdictFirstIdx );
		}
		subdictFirstIdx.put( pkey, Buff );

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator > subdictEachIdx;
		if( dictByEachIdx.containsKey( keyEachIdx ) ) {
			subdictEachIdx = dictByEachIdx.get( keyEachIdx );
		}
		else {
			subdictEachIdx = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator >();
			dictByEachIdx.put( keyEachIdx, subdictEachIdx );
		}
		subdictEachIdx.put( pkey, Buff );

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator > subdictLastIdx;
		if( dictByLastIdx.containsKey( keyLastIdx ) ) {
			subdictLastIdx = dictByLastIdx.get( keyLastIdx );
		}
		else {
			subdictLastIdx = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator >();
			dictByLastIdx.put( keyLastIdx, subdictLastIdx );
		}
		subdictLastIdx.put( pkey, Buff );

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator > subdictLoneIdx;
		if( dictByLoneIdx.containsKey( keyLoneIdx ) ) {
			subdictLoneIdx = dictByLoneIdx.get( keyLoneIdx );
		}
		else {
			subdictLoneIdx = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator >();
			dictByLoneIdx.put( keyLoneIdx, subdictLoneIdx );
		}
		subdictLoneIdx.put( pkey, Buff );

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator > subdictEmptyIdx;
		if( dictByEmptyIdx.containsKey( keyEmptyIdx ) ) {
			subdictEmptyIdx = dictByEmptyIdx.get( keyEmptyIdx );
		}
		else {
			subdictEmptyIdx = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator >();
			dictByEmptyIdx.put( keyEmptyIdx, subdictEmptyIdx );
		}
		subdictEmptyIdx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbGelIterator.CLASS_CODE) {
				GiKbBuffGelIterator retbuff = ((GiKbBuffGelIterator)(schema.getGiKbBuffFactory().getFactoryGelIterator().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbGelIterator readDerived( IGiKbAuthorization Authorization,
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

	public IGiKbGelIterator readDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelIterator.readDerived";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		IGiKbGelIterator buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelIterator lockDerived( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelIterator.lockDerived";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( PKey.getRequiredTenantId() );
		key.setRequiredGelCacheId( PKey.getRequiredGelCacheId() );
		key.setRequiredGelInstId( PKey.getRequiredGelInstId() );
		IGiKbGelIterator buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelIterator[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamGelIterator.readAllDerived";
		IGiKbGelIterator[] retList = new IGiKbGelIterator[ dictByPKey.values().size() ];
		Iterator< GiKbBuffGelIterator > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbGelIterator[] readDerivedByTenantIdx( IGiKbAuthorization Authorization,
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
			ArrayList<IGiKbGelIterator> filteredList = new ArrayList<IGiKbGelIterator>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelIterator ) ) {
					filteredList.add( (IGiKbGelIterator)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelIterator[0] ) );
		}
	}

	@Override
	public IGiKbGelIterator[] readDerivedByGelCacheIdx( IGiKbAuthorization Authorization,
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
			ArrayList<IGiKbGelIterator> filteredList = new ArrayList<IGiKbGelIterator>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelIterator ) ) {
					filteredList.add( (IGiKbGelIterator)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelIterator[0] ) );
		}
	}

	@Override
	public IGiKbGelIterator[] readDerivedByChainIdx( IGiKbAuthorization Authorization,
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
			ArrayList<IGiKbGelIterator> filteredList = new ArrayList<IGiKbGelIterator>();
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[idx];
				if( ( buff != null ) && ( buff instanceof IGiKbGelIterator ) ) {
					filteredList.add( (IGiKbGelIterator)buff );
				}
			}
			return( filteredList.toArray( new IGiKbGelIterator[0] ) );
		}
	}

	@Override
	public IGiKbGelIterator[] readDerivedByBeforeIdx( IGiKbAuthorization Authorization,
		String ExpandBefore )
	{
		final String S_ProcName = "GiKbRamGelIterator.readDerivedByBeforeIdx";
		GiKbBuffGelIteratorByBeforeIdxKey key = (GiKbBuffGelIteratorByBeforeIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByBeforeIdxKey();

		key.setOptionalExpandBefore( ExpandBefore );
		IGiKbGelIterator[] recArray;
		if( dictByBeforeIdx.containsKey( key ) ) {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator > subdictBeforeIdx
				= dictByBeforeIdx.get( key );
			recArray = new IGiKbGelIterator[ subdictBeforeIdx.size() ];
			Iterator< GiKbBuffGelIterator > iter = subdictBeforeIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator > subdictBeforeIdx
				= new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator >();
			dictByBeforeIdx.put( key, subdictBeforeIdx );
			recArray = new IGiKbGelIterator[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelIterator[] readDerivedByFirstIdx( IGiKbAuthorization Authorization,
		String ExpandFirst )
	{
		final String S_ProcName = "GiKbRamGelIterator.readDerivedByFirstIdx";
		GiKbBuffGelIteratorByFirstIdxKey key = (GiKbBuffGelIteratorByFirstIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByFirstIdxKey();

		key.setOptionalExpandFirst( ExpandFirst );
		IGiKbGelIterator[] recArray;
		if( dictByFirstIdx.containsKey( key ) ) {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator > subdictFirstIdx
				= dictByFirstIdx.get( key );
			recArray = new IGiKbGelIterator[ subdictFirstIdx.size() ];
			Iterator< GiKbBuffGelIterator > iter = subdictFirstIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator > subdictFirstIdx
				= new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator >();
			dictByFirstIdx.put( key, subdictFirstIdx );
			recArray = new IGiKbGelIterator[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelIterator[] readDerivedByEachIdx( IGiKbAuthorization Authorization,
		String ExpandEach )
	{
		final String S_ProcName = "GiKbRamGelIterator.readDerivedByEachIdx";
		GiKbBuffGelIteratorByEachIdxKey key = (GiKbBuffGelIteratorByEachIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByEachIdxKey();

		key.setRequiredExpandEach( ExpandEach );
		IGiKbGelIterator[] recArray;
		if( dictByEachIdx.containsKey( key ) ) {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator > subdictEachIdx
				= dictByEachIdx.get( key );
			recArray = new IGiKbGelIterator[ subdictEachIdx.size() ];
			Iterator< GiKbBuffGelIterator > iter = subdictEachIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator > subdictEachIdx
				= new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator >();
			dictByEachIdx.put( key, subdictEachIdx );
			recArray = new IGiKbGelIterator[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelIterator[] readDerivedByLastIdx( IGiKbAuthorization Authorization,
		String ExpandLast )
	{
		final String S_ProcName = "GiKbRamGelIterator.readDerivedByLastIdx";
		GiKbBuffGelIteratorByLastIdxKey key = (GiKbBuffGelIteratorByLastIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByLastIdxKey();

		key.setOptionalExpandLast( ExpandLast );
		IGiKbGelIterator[] recArray;
		if( dictByLastIdx.containsKey( key ) ) {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator > subdictLastIdx
				= dictByLastIdx.get( key );
			recArray = new IGiKbGelIterator[ subdictLastIdx.size() ];
			Iterator< GiKbBuffGelIterator > iter = subdictLastIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator > subdictLastIdx
				= new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator >();
			dictByLastIdx.put( key, subdictLastIdx );
			recArray = new IGiKbGelIterator[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelIterator[] readDerivedByLoneIdx( IGiKbAuthorization Authorization,
		String ExpandLone )
	{
		final String S_ProcName = "GiKbRamGelIterator.readDerivedByLoneIdx";
		GiKbBuffGelIteratorByLoneIdxKey key = (GiKbBuffGelIteratorByLoneIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByLoneIdxKey();

		key.setOptionalExpandLone( ExpandLone );
		IGiKbGelIterator[] recArray;
		if( dictByLoneIdx.containsKey( key ) ) {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator > subdictLoneIdx
				= dictByLoneIdx.get( key );
			recArray = new IGiKbGelIterator[ subdictLoneIdx.size() ];
			Iterator< GiKbBuffGelIterator > iter = subdictLoneIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator > subdictLoneIdx
				= new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator >();
			dictByLoneIdx.put( key, subdictLoneIdx );
			recArray = new IGiKbGelIterator[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelIterator[] readDerivedByEmptyIdx( IGiKbAuthorization Authorization,
		String ExpandEmpty )
	{
		final String S_ProcName = "GiKbRamGelIterator.readDerivedByEmptyIdx";
		GiKbBuffGelIteratorByEmptyIdxKey key = (GiKbBuffGelIteratorByEmptyIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByEmptyIdxKey();

		key.setOptionalExpandEmpty( ExpandEmpty );
		IGiKbGelIterator[] recArray;
		if( dictByEmptyIdx.containsKey( key ) ) {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator > subdictEmptyIdx
				= dictByEmptyIdx.get( key );
			recArray = new IGiKbGelIterator[ subdictEmptyIdx.size() ];
			Iterator< GiKbBuffGelIterator > iter = subdictEmptyIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator > subdictEmptyIdx
				= new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator >();
			dictByEmptyIdx.put( key, subdictEmptyIdx );
			recArray = new IGiKbGelIterator[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbGelIterator readDerivedByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readDerivedByPIdx() ";
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		IGiKbGelIterator buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelIterator readRec( IGiKbAuthorization Authorization,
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
	public IGiKbGelIterator readRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "GiKbRamGelIterator.readRec";
		IGiKbGelIterator buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGelIterator.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelIterator lockRec( IGiKbAuthorization Authorization,
		IGiKbGelInstructionPKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbGelIterator buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbGelIterator.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbGelIterator[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamGelIterator.readAllRec";
		IGiKbGelIterator buff;
		ArrayList<IGiKbGelIterator> filteredList = new ArrayList<IGiKbGelIterator>();
		IGiKbGelIterator[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelIterator.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelIterator[0] ) );
	}

	@Override
	public IGiKbGelIterator readRecByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByPIdx() ";
		IGiKbGelIterator buff = readDerivedByPIdx( Authorization,
			TenantId,
			GelCacheId,
			GelInstId );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
			return( (IGiKbGelIterator)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbGelIterator[] readRecByTenantIdx( IGiKbAuthorization Authorization,
		long TenantId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByTenantIdx() ";
		IGiKbGelIterator buff;
		ArrayList<IGiKbGelIterator> filteredList = new ArrayList<IGiKbGelIterator>();
		IGiKbGelIterator[] buffList = readDerivedByTenantIdx( Authorization,
			TenantId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelIterator)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelIterator[0] ) );
	}

	@Override
	public IGiKbGelIterator[] readRecByGelCacheIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByGelCacheIdx() ";
		IGiKbGelIterator buff;
		ArrayList<IGiKbGelIterator> filteredList = new ArrayList<IGiKbGelIterator>();
		IGiKbGelIterator[] buffList = readDerivedByGelCacheIdx( Authorization,
			TenantId,
			GelCacheId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelIterator)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelIterator[0] ) );
	}

	@Override
	public IGiKbGelIterator[] readRecByChainIdx( IGiKbAuthorization Authorization,
		Long ChainInstTenantId,
		Long ChainInstGelCacheId,
		Long ChainInstGelInstId )
	{
		final String S_ProcName = "GiKbRamGelInstruction.readRecByChainIdx() ";
		IGiKbGelIterator buff;
		ArrayList<IGiKbGelIterator> filteredList = new ArrayList<IGiKbGelIterator>();
		IGiKbGelIterator[] buffList = readDerivedByChainIdx( Authorization,
			ChainInstTenantId,
			ChainInstGelCacheId,
			ChainInstGelInstId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelInstruction.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelIterator)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelIterator[0] ) );
	}

	@Override
	public IGiKbGelIterator[] readRecByBeforeIdx( IGiKbAuthorization Authorization,
		String ExpandBefore )
	{
		final String S_ProcName = "GiKbRamGelIterator.readRecByBeforeIdx() ";
		IGiKbGelIterator buff;
		ArrayList<IGiKbGelIterator> filteredList = new ArrayList<IGiKbGelIterator>();
		IGiKbGelIterator[] buffList = readDerivedByBeforeIdx( Authorization,
			ExpandBefore );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelIterator.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelIterator)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelIterator[0] ) );
	}

	@Override
	public IGiKbGelIterator[] readRecByFirstIdx( IGiKbAuthorization Authorization,
		String ExpandFirst )
	{
		final String S_ProcName = "GiKbRamGelIterator.readRecByFirstIdx() ";
		IGiKbGelIterator buff;
		ArrayList<IGiKbGelIterator> filteredList = new ArrayList<IGiKbGelIterator>();
		IGiKbGelIterator[] buffList = readDerivedByFirstIdx( Authorization,
			ExpandFirst );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelIterator.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelIterator)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelIterator[0] ) );
	}

	@Override
	public IGiKbGelIterator[] readRecByEachIdx( IGiKbAuthorization Authorization,
		String ExpandEach )
	{
		final String S_ProcName = "GiKbRamGelIterator.readRecByEachIdx() ";
		IGiKbGelIterator buff;
		ArrayList<IGiKbGelIterator> filteredList = new ArrayList<IGiKbGelIterator>();
		IGiKbGelIterator[] buffList = readDerivedByEachIdx( Authorization,
			ExpandEach );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelIterator.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelIterator)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelIterator[0] ) );
	}

	@Override
	public IGiKbGelIterator[] readRecByLastIdx( IGiKbAuthorization Authorization,
		String ExpandLast )
	{
		final String S_ProcName = "GiKbRamGelIterator.readRecByLastIdx() ";
		IGiKbGelIterator buff;
		ArrayList<IGiKbGelIterator> filteredList = new ArrayList<IGiKbGelIterator>();
		IGiKbGelIterator[] buffList = readDerivedByLastIdx( Authorization,
			ExpandLast );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelIterator.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelIterator)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelIterator[0] ) );
	}

	@Override
	public IGiKbGelIterator[] readRecByLoneIdx( IGiKbAuthorization Authorization,
		String ExpandLone )
	{
		final String S_ProcName = "GiKbRamGelIterator.readRecByLoneIdx() ";
		IGiKbGelIterator buff;
		ArrayList<IGiKbGelIterator> filteredList = new ArrayList<IGiKbGelIterator>();
		IGiKbGelIterator[] buffList = readDerivedByLoneIdx( Authorization,
			ExpandLone );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelIterator.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelIterator)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelIterator[0] ) );
	}

	@Override
	public IGiKbGelIterator[] readRecByEmptyIdx( IGiKbAuthorization Authorization,
		String ExpandEmpty )
	{
		final String S_ProcName = "GiKbRamGelIterator.readRecByEmptyIdx() ";
		IGiKbGelIterator buff;
		ArrayList<IGiKbGelIterator> filteredList = new ArrayList<IGiKbGelIterator>();
		IGiKbGelIterator[] buffList = readDerivedByEmptyIdx( Authorization,
			ExpandEmpty );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbGelIterator.CLASS_CODE ) ) {
				filteredList.add( (IGiKbGelIterator)buff );
			}
		}
		return( filteredList.toArray( new IGiKbGelIterator[0] ) );
	}

	@Override
	public IGiKbGelIterator updateGelIterator( IGiKbAuthorization Authorization,
		IGiKbGelIterator iBuff )
	{
		GiKbBuffGelIterator Buff = (GiKbBuffGelIterator)(schema.getTableGelInstruction().updateGelInstruction( Authorization,	iBuff ));
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		pkey = (GiKbBuffGelInstructionPKey)Buff.getPKey();
		GiKbBuffGelIterator existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateGelIterator",
				"Existing record not found",
				"Existing record not found",
				"GelIterator",
				"GelIterator",
				pkey );
		}
		GiKbBuffGelIteratorByBeforeIdxKey existingKeyBeforeIdx = (GiKbBuffGelIteratorByBeforeIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByBeforeIdxKey();
		existingKeyBeforeIdx.setOptionalExpandBefore( existing.getOptionalExpandBefore() );

		GiKbBuffGelIteratorByBeforeIdxKey newKeyBeforeIdx = (GiKbBuffGelIteratorByBeforeIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByBeforeIdxKey();
		newKeyBeforeIdx.setOptionalExpandBefore( Buff.getOptionalExpandBefore() );

		GiKbBuffGelIteratorByFirstIdxKey existingKeyFirstIdx = (GiKbBuffGelIteratorByFirstIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByFirstIdxKey();
		existingKeyFirstIdx.setOptionalExpandFirst( existing.getOptionalExpandFirst() );

		GiKbBuffGelIteratorByFirstIdxKey newKeyFirstIdx = (GiKbBuffGelIteratorByFirstIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByFirstIdxKey();
		newKeyFirstIdx.setOptionalExpandFirst( Buff.getOptionalExpandFirst() );

		GiKbBuffGelIteratorByEachIdxKey existingKeyEachIdx = (GiKbBuffGelIteratorByEachIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByEachIdxKey();
		existingKeyEachIdx.setRequiredExpandEach( existing.getRequiredExpandEach() );

		GiKbBuffGelIteratorByEachIdxKey newKeyEachIdx = (GiKbBuffGelIteratorByEachIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByEachIdxKey();
		newKeyEachIdx.setRequiredExpandEach( Buff.getRequiredExpandEach() );

		GiKbBuffGelIteratorByLastIdxKey existingKeyLastIdx = (GiKbBuffGelIteratorByLastIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByLastIdxKey();
		existingKeyLastIdx.setOptionalExpandLast( existing.getOptionalExpandLast() );

		GiKbBuffGelIteratorByLastIdxKey newKeyLastIdx = (GiKbBuffGelIteratorByLastIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByLastIdxKey();
		newKeyLastIdx.setOptionalExpandLast( Buff.getOptionalExpandLast() );

		GiKbBuffGelIteratorByLoneIdxKey existingKeyLoneIdx = (GiKbBuffGelIteratorByLoneIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByLoneIdxKey();
		existingKeyLoneIdx.setOptionalExpandLone( existing.getOptionalExpandLone() );

		GiKbBuffGelIteratorByLoneIdxKey newKeyLoneIdx = (GiKbBuffGelIteratorByLoneIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByLoneIdxKey();
		newKeyLoneIdx.setOptionalExpandLone( Buff.getOptionalExpandLone() );

		GiKbBuffGelIteratorByEmptyIdxKey existingKeyEmptyIdx = (GiKbBuffGelIteratorByEmptyIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByEmptyIdxKey();
		existingKeyEmptyIdx.setOptionalExpandEmpty( existing.getOptionalExpandEmpty() );

		GiKbBuffGelIteratorByEmptyIdxKey newKeyEmptyIdx = (GiKbBuffGelIteratorByEmptyIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByEmptyIdxKey();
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
						"updateGelIterator",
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

		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		subdict = dictByBeforeIdx.get( existingKeyBeforeIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByBeforeIdx.containsKey( newKeyBeforeIdx ) ) {
			subdict = dictByBeforeIdx.get( newKeyBeforeIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator >();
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
			subdict = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator >();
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
			subdict = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator >();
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
			subdict = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator >();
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
			subdict = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator >();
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
			subdict = new HashMap< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator >();
			dictByEmptyIdx.put( newKeyEmptyIdx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteGelIterator( IGiKbAuthorization Authorization,
		IGiKbGelIterator iBuff )
	{
		final String S_ProcName = "GiKbRamGelIteratorTable.deleteGelIterator() ";
		GiKbBuffGelIterator Buff = (GiKbBuffGelIterator)ensureRec(iBuff);
		int classCode;
		GiKbBuffGelInstructionPKey pkey = (GiKbBuffGelInstructionPKey)(Buff.getPKey());
		GiKbBuffGelIterator existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteGelIterator",
				pkey );
		}
		GiKbBuffGelIteratorByBeforeIdxKey keyBeforeIdx = (GiKbBuffGelIteratorByBeforeIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByBeforeIdxKey();
		keyBeforeIdx.setOptionalExpandBefore( existing.getOptionalExpandBefore() );

		GiKbBuffGelIteratorByFirstIdxKey keyFirstIdx = (GiKbBuffGelIteratorByFirstIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByFirstIdxKey();
		keyFirstIdx.setOptionalExpandFirst( existing.getOptionalExpandFirst() );

		GiKbBuffGelIteratorByEachIdxKey keyEachIdx = (GiKbBuffGelIteratorByEachIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByEachIdxKey();
		keyEachIdx.setRequiredExpandEach( existing.getRequiredExpandEach() );

		GiKbBuffGelIteratorByLastIdxKey keyLastIdx = (GiKbBuffGelIteratorByLastIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByLastIdxKey();
		keyLastIdx.setOptionalExpandLast( existing.getOptionalExpandLast() );

		GiKbBuffGelIteratorByLoneIdxKey keyLoneIdx = (GiKbBuffGelIteratorByLoneIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByLoneIdxKey();
		keyLoneIdx.setOptionalExpandLone( existing.getOptionalExpandLone() );

		GiKbBuffGelIteratorByEmptyIdxKey keyEmptyIdx = (GiKbBuffGelIteratorByEmptyIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByEmptyIdxKey();
		keyEmptyIdx.setOptionalExpandEmpty( existing.getOptionalExpandEmpty() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< GiKbBuffGelInstructionPKey, GiKbBuffGelIterator > subdict;

		dictByPKey.remove( pkey );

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
	public void deleteGelIteratorByBeforeIdx( IGiKbAuthorization Authorization,
		String argExpandBefore )
	{
		GiKbBuffGelIteratorByBeforeIdxKey key = (GiKbBuffGelIteratorByBeforeIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByBeforeIdxKey();
		key.setOptionalExpandBefore( argExpandBefore );
		deleteGelIteratorByBeforeIdx( Authorization, key );
	}

	@Override
	public void deleteGelIteratorByBeforeIdx( IGiKbAuthorization Authorization,
		IGiKbGelIteratorByBeforeIdxKey argKey )
	{
		GiKbBuffGelIterator cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalExpandBefore() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelIterator> matchSet = new LinkedList<GiKbBuffGelIterator>();
		Iterator<GiKbBuffGelIterator> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelIterator> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelIterator)(schema.getTableGelIterator().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelIterator( Authorization, cur );
		}
	}

	@Override
	public void deleteGelIteratorByFirstIdx( IGiKbAuthorization Authorization,
		String argExpandFirst )
	{
		GiKbBuffGelIteratorByFirstIdxKey key = (GiKbBuffGelIteratorByFirstIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByFirstIdxKey();
		key.setOptionalExpandFirst( argExpandFirst );
		deleteGelIteratorByFirstIdx( Authorization, key );
	}

	@Override
	public void deleteGelIteratorByFirstIdx( IGiKbAuthorization Authorization,
		IGiKbGelIteratorByFirstIdxKey argKey )
	{
		GiKbBuffGelIterator cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalExpandFirst() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelIterator> matchSet = new LinkedList<GiKbBuffGelIterator>();
		Iterator<GiKbBuffGelIterator> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelIterator> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelIterator)(schema.getTableGelIterator().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelIterator( Authorization, cur );
		}
	}

	@Override
	public void deleteGelIteratorByEachIdx( IGiKbAuthorization Authorization,
		String argExpandEach )
	{
		GiKbBuffGelIteratorByEachIdxKey key = (GiKbBuffGelIteratorByEachIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByEachIdxKey();
		key.setRequiredExpandEach( argExpandEach );
		deleteGelIteratorByEachIdx( Authorization, key );
	}

	@Override
	public void deleteGelIteratorByEachIdx( IGiKbAuthorization Authorization,
		IGiKbGelIteratorByEachIdxKey argKey )
	{
		GiKbBuffGelIterator cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelIterator> matchSet = new LinkedList<GiKbBuffGelIterator>();
		Iterator<GiKbBuffGelIterator> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelIterator> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelIterator)(schema.getTableGelIterator().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelIterator( Authorization, cur );
		}
	}

	@Override
	public void deleteGelIteratorByLastIdx( IGiKbAuthorization Authorization,
		String argExpandLast )
	{
		GiKbBuffGelIteratorByLastIdxKey key = (GiKbBuffGelIteratorByLastIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByLastIdxKey();
		key.setOptionalExpandLast( argExpandLast );
		deleteGelIteratorByLastIdx( Authorization, key );
	}

	@Override
	public void deleteGelIteratorByLastIdx( IGiKbAuthorization Authorization,
		IGiKbGelIteratorByLastIdxKey argKey )
	{
		GiKbBuffGelIterator cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalExpandLast() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelIterator> matchSet = new LinkedList<GiKbBuffGelIterator>();
		Iterator<GiKbBuffGelIterator> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelIterator> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelIterator)(schema.getTableGelIterator().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelIterator( Authorization, cur );
		}
	}

	@Override
	public void deleteGelIteratorByLoneIdx( IGiKbAuthorization Authorization,
		String argExpandLone )
	{
		GiKbBuffGelIteratorByLoneIdxKey key = (GiKbBuffGelIteratorByLoneIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByLoneIdxKey();
		key.setOptionalExpandLone( argExpandLone );
		deleteGelIteratorByLoneIdx( Authorization, key );
	}

	@Override
	public void deleteGelIteratorByLoneIdx( IGiKbAuthorization Authorization,
		IGiKbGelIteratorByLoneIdxKey argKey )
	{
		GiKbBuffGelIterator cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalExpandLone() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelIterator> matchSet = new LinkedList<GiKbBuffGelIterator>();
		Iterator<GiKbBuffGelIterator> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelIterator> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelIterator)(schema.getTableGelIterator().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelIterator( Authorization, cur );
		}
	}

	@Override
	public void deleteGelIteratorByEmptyIdx( IGiKbAuthorization Authorization,
		String argExpandEmpty )
	{
		GiKbBuffGelIteratorByEmptyIdxKey key = (GiKbBuffGelIteratorByEmptyIdxKey)schema.getGiKbBuffFactory().getFactoryGelIterator().newByEmptyIdxKey();
		key.setOptionalExpandEmpty( argExpandEmpty );
		deleteGelIteratorByEmptyIdx( Authorization, key );
	}

	@Override
	public void deleteGelIteratorByEmptyIdx( IGiKbAuthorization Authorization,
		IGiKbGelIteratorByEmptyIdxKey argKey )
	{
		GiKbBuffGelIterator cur;
		boolean anyNotNull = false;
		if( argKey.getOptionalExpandEmpty() != null ) {
			anyNotNull = true;
		}
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelIterator> matchSet = new LinkedList<GiKbBuffGelIterator>();
		Iterator<GiKbBuffGelIterator> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelIterator> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelIterator)(schema.getTableGelIterator().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelIterator( Authorization, cur );
		}
	}

	@Override
	public void deleteGelIteratorByPIdx( IGiKbAuthorization Authorization,
		long TenantId,
		long GelCacheId,
		long GelInstId )
	{
		GiKbBuffGelInstructionPKey key = (GiKbBuffGelInstructionPKey)(schema.getGiKbBuffFactory().getFactoryGelInstruction().newPKey());
		key.setRequiredTenantId( TenantId );
		key.setRequiredGelCacheId( GelCacheId );
		key.setRequiredGelInstId( GelInstId );
		deleteGelIteratorByPIdx( Authorization, key );
	}

	@Override
	public void deleteGelIteratorByPIdx( IGiKbAuthorization Authorization,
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
		GiKbBuffGelIterator cur;
		LinkedList<GiKbBuffGelIterator> matchSet = new LinkedList<GiKbBuffGelIterator>();
		Iterator<GiKbBuffGelIterator> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelIterator> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelIterator)(schema.getTableGelIterator().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelIterator( Authorization, cur );
		}
	}

	@Override
	public void deleteGelIteratorByTenantIdx( IGiKbAuthorization Authorization,
		long argTenantId )
	{
		GiKbBuffGelInstructionByTenantIdxKey key = (GiKbBuffGelInstructionByTenantIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByTenantIdxKey();
		key.setRequiredTenantId( argTenantId );
		deleteGelIteratorByTenantIdx( Authorization, key );
	}

	@Override
	public void deleteGelIteratorByTenantIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByTenantIdxKey argKey )
	{
		GiKbBuffGelIterator cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelIterator> matchSet = new LinkedList<GiKbBuffGelIterator>();
		Iterator<GiKbBuffGelIterator> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelIterator> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelIterator)(schema.getTableGelIterator().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelIterator( Authorization, cur );
		}
	}

	@Override
	public void deleteGelIteratorByGelCacheIdx( IGiKbAuthorization Authorization,
		long argTenantId,
		long argGelCacheId )
	{
		GiKbBuffGelInstructionByGelCacheIdxKey key = (GiKbBuffGelInstructionByGelCacheIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByGelCacheIdxKey();
		key.setRequiredTenantId( argTenantId );
		key.setRequiredGelCacheId( argGelCacheId );
		deleteGelIteratorByGelCacheIdx( Authorization, key );
	}

	@Override
	public void deleteGelIteratorByGelCacheIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByGelCacheIdxKey argKey )
	{
		GiKbBuffGelIterator cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffGelIterator> matchSet = new LinkedList<GiKbBuffGelIterator>();
		Iterator<GiKbBuffGelIterator> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelIterator> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelIterator)(schema.getTableGelIterator().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelIterator( Authorization, cur );
		}
	}

	@Override
	public void deleteGelIteratorByChainIdx( IGiKbAuthorization Authorization,
		Long argChainInstTenantId,
		Long argChainInstGelCacheId,
		Long argChainInstGelInstId )
	{
		GiKbBuffGelInstructionByChainIdxKey key = (GiKbBuffGelInstructionByChainIdxKey)schema.getGiKbBuffFactory().getFactoryGelInstruction().newByChainIdxKey();
		key.setOptionalChainInstTenantId( argChainInstTenantId );
		key.setOptionalChainInstGelCacheId( argChainInstGelCacheId );
		key.setOptionalChainInstGelInstId( argChainInstGelInstId );
		deleteGelIteratorByChainIdx( Authorization, key );
	}

	@Override
	public void deleteGelIteratorByChainIdx( IGiKbAuthorization Authorization,
		IGiKbGelInstructionByChainIdxKey argKey )
	{
		GiKbBuffGelIterator cur;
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
		LinkedList<GiKbBuffGelIterator> matchSet = new LinkedList<GiKbBuffGelIterator>();
		Iterator<GiKbBuffGelIterator> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffGelIterator> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffGelIterator)(schema.getTableGelIterator().readDerivedByPIdx( Authorization,
				cur.getRequiredTenantId(),
				cur.getRequiredGelCacheId(),
				cur.getRequiredGelInstId() ));
			deleteGelIterator( Authorization, cur );
		}
	}
}

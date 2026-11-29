
// Description: Java 25 in-memory RAM DbIO implementation for SecDevice.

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
 *	GiKbRamSecDeviceTable in-memory RAM DbIO implementation
 *	for SecDevice.
 */
public class GiKbRamSecDeviceTable
	implements IGiKbSecDeviceTable
{
	private IGiKbSchema schema;
	private Map< IGiKbSecDevicePKey,
				GiKbBuffSecDevice > dictByPKey
		= new HashMap< IGiKbSecDevicePKey,
				GiKbBuffSecDevice >();
	private Map< GiKbBuffSecDeviceByNameIdxKey,
			GiKbBuffSecDevice > dictByNameIdx
		= new HashMap< GiKbBuffSecDeviceByNameIdxKey,
			GiKbBuffSecDevice >();
	private Map< GiKbBuffSecDeviceByUserIdxKey,
				Map< GiKbBuffSecDevicePKey,
					GiKbBuffSecDevice >> dictByUserIdx
		= new HashMap< GiKbBuffSecDeviceByUserIdxKey,
				Map< GiKbBuffSecDevicePKey,
					GiKbBuffSecDevice >>();

	public GiKbRamSecDeviceTable( IGiKbSchema argSchema ) {
		schema = argSchema;
	}

	public GiKbBuffSecDevice ensureRec(IGiKbSecDevice rec) {
		return (((GiKbBuffSecDeviceFactoryService)(schema.getGiKbBuffFactory().getFactorySecDevice())).ensureRec(rec));
	}

	@Override
	public IGiKbSecDevice createSecDevice( IGiKbAuthorization Authorization,
		IGiKbSecDevice iBuff )
	{
		final String S_ProcName = "createSecDevice";
		
		GiKbBuffSecDevice Buff = (GiKbBuffSecDevice)ensureRec(iBuff);
		GiKbBuffSecDevicePKey pkey = (GiKbBuffSecDevicePKey)(schema.getGiKbBuffFactory().getFactorySecDevice().newPKey());
		pkey.setRequiredSecUserId(Buff.getRequiredSecUserId());
		pkey.setRequiredSecUserId( Buff.getRequiredSecUserId() );
		pkey.setRequiredDevName( Buff.getRequiredDevName() );
		Buff.setRequiredContainerSecUser( pkey.getRequiredSecUserId() );
		Buff.setRequiredSecUserId( pkey.getRequiredSecUserId() );
		Buff.setRequiredDevName( pkey.getRequiredDevName() );
		GiKbBuffSecDeviceByNameIdxKey keyNameIdx = (GiKbBuffSecDeviceByNameIdxKey)schema.getGiKbBuffFactory().getFactorySecDevice().newByNameIdxKey();
		keyNameIdx.setRequiredSecUserId( Buff.getRequiredSecUserId() );
		keyNameIdx.setRequiredDevName( Buff.getRequiredDevName() );

		GiKbBuffSecDeviceByUserIdxKey keyUserIdx = (GiKbBuffSecDeviceByUserIdxKey)schema.getGiKbBuffFactory().getFactorySecDevice().newByUserIdxKey();
		keyUserIdx.setRequiredSecUserId( Buff.getRequiredSecUserId() );

		// Validate unique indexes

		if( dictByPKey.containsKey( pkey ) ) {
			throw new CFPrimaryKeyNotNewException( getClass(), S_ProcName, pkey );
		}

		if( dictByNameIdx.containsKey( keyNameIdx ) ) {
			throw new CFUniqueIndexViolationException( getClass(),
				S_ProcName,
				"SecDeviceNameIdx",
				"SecDeviceNameIdx",
				keyNameIdx );
		}

		// Validate foreign keys

		{
			boolean allNull = true;
			allNull = false;
			if( ! allNull ) {
				if( null == schema.getTableSecUser().readDerivedByIdIdx( Authorization,
						Buff.getRequiredSecUserId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						S_ProcName,
						"Container",
						"Container",
						"SecDeviceSecUser",
						"SecDeviceSecUser",
						"SecUser",
						"SecUser",
						null );
				}
			}
		}

		// Proceed with adding the new record

		dictByPKey.put( pkey, Buff );

		dictByNameIdx.put( keyNameIdx, Buff );

		Map< GiKbBuffSecDevicePKey, GiKbBuffSecDevice > subdictUserIdx;
		if( dictByUserIdx.containsKey( keyUserIdx ) ) {
			subdictUserIdx = dictByUserIdx.get( keyUserIdx );
		}
		else {
			subdictUserIdx = new HashMap< GiKbBuffSecDevicePKey, GiKbBuffSecDevice >();
			dictByUserIdx.put( keyUserIdx, subdictUserIdx );
		}
		subdictUserIdx.put( pkey, Buff );

		if (Buff == null) {
			return( null );
		}
		else {
			int classCode = Buff.getClassCode();
			if (classCode == IGiKbSecDevice.CLASS_CODE) {
				GiKbBuffSecDevice retbuff = ((GiKbBuffSecDevice)(schema.getGiKbBuffFactory().getFactorySecDevice().newRec()));
				retbuff.set(Buff);
				return( retbuff );
			}
			else {
				throw new CFUnsupportedClassException(getClass(), S_ProcName, "-create-buff-cloning-", (Integer)classCode, "Classcode not recognized: " + Integer.toString(classCode));
			}
		}
	}

	@Override
	public IGiKbSecDevice readDerived( IGiKbAuthorization Authorization,
		UUID SecUserId,
		String DevName )
	{
		{	$implCommaIJavaOptAtomType$ testSecUserId = SecUserId;
			if (testSecUserId == null) {
				return( null );
			}
		}
		{	$implCommaIJavaOptAtomType$ testDevName = DevName;
			if (testDevName == null) {
				return( null );
			}
		}
		GiKbBuffSecDevicePKey key = (GiKbBuffSecDevicePKey)(schema.getGiKbBuffFactory().getFactorySecDevice().newPKey());
		key.setRequiredSecUserId( SecUserId );
		key.setRequiredDevName( DevName );
		return( readDerived( Authorization, key ) );
	}

	public IGiKbSecDevice readDerived( IGiKbAuthorization Authorization,
		IGiKbSecDevicePKey PKey )
	{
		final String S_ProcName = "GiKbRamSecDevice.readDerived";
		GiKbBuffSecDevicePKey key = (GiKbBuffSecDevicePKey)(schema.getGiKbBuffFactory().getFactorySecDevice().newPKey());
		key.setRequiredSecUserId( PKey.getRequiredSecUserId() );
		key.setRequiredDevName( PKey.getRequiredDevName() );
		IGiKbSecDevice buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecDevice lockDerived( IGiKbAuthorization Authorization,
		IGiKbSecDevicePKey PKey )
	{
		final String S_ProcName = "GiKbRamSecDevice.lockDerived";
		GiKbBuffSecDevicePKey key = (GiKbBuffSecDevicePKey)(schema.getGiKbBuffFactory().getFactorySecDevice().newPKey());
		key.setRequiredSecUserId( PKey.getRequiredSecUserId() );
		key.setRequiredDevName( PKey.getRequiredDevName() );
		IGiKbSecDevice buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecDevice[] readAllDerived( IGiKbAuthorization Authorization ) {
		final String S_ProcName = "GiKbRamSecDevice.readAllDerived";
		IGiKbSecDevice[] retList = new IGiKbSecDevice[ dictByPKey.values().size() ];
		Iterator< GiKbBuffSecDevice > iter = dictByPKey.values().iterator();
		int idx = 0;
		while( iter.hasNext() ) {
			retList[ idx++ ] = iter.next();
		}
		return( retList );
	}

	@Override
	public IGiKbSecDevice readDerivedByNameIdx( IGiKbAuthorization Authorization,
		UUID SecUserId,
		String DevName )
	{
		final String S_ProcName = "GiKbRamSecDevice.readDerivedByNameIdx";
		GiKbBuffSecDeviceByNameIdxKey key = (GiKbBuffSecDeviceByNameIdxKey)schema.getGiKbBuffFactory().getFactorySecDevice().newByNameIdxKey();

		key.setRequiredSecUserId( SecUserId );
		key.setRequiredDevName( DevName );
		IGiKbSecDevice buff;
		if( dictByNameIdx.containsKey( key ) ) {
			buff = dictByNameIdx.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecDevice[] readDerivedByUserIdx( IGiKbAuthorization Authorization,
		UUID SecUserId )
	{
		final String S_ProcName = "GiKbRamSecDevice.readDerivedByUserIdx";
		GiKbBuffSecDeviceByUserIdxKey key = (GiKbBuffSecDeviceByUserIdxKey)schema.getGiKbBuffFactory().getFactorySecDevice().newByUserIdxKey();

		key.setRequiredSecUserId( SecUserId );
		IGiKbSecDevice[] recArray;
		if( dictByUserIdx.containsKey( key ) ) {
			Map< GiKbBuffSecDevicePKey, GiKbBuffSecDevice > subdictUserIdx
				= dictByUserIdx.get( key );
			recArray = new IGiKbSecDevice[ subdictUserIdx.size() ];
			Iterator< GiKbBuffSecDevice > iter = subdictUserIdx.values().iterator();
			int idx = 0;
			while( iter.hasNext() ) {
				recArray[ idx++ ] = iter.next();
			}
		}
		else {
			Map< GiKbBuffSecDevicePKey, GiKbBuffSecDevice > subdictUserIdx
				= new HashMap< GiKbBuffSecDevicePKey, GiKbBuffSecDevice >();
			dictByUserIdx.put( key, subdictUserIdx );
			recArray = new IGiKbSecDevice[0];
		}
		return( recArray );
	}

	@Override
	public IGiKbSecDevice readDerivedByIdIdx( IGiKbAuthorization Authorization,
		UUID SecUserId,
		String DevName )
	{
		final String S_ProcName = "GiKbRamSecDevice.readDerivedByIdIdx() ";
		GiKbBuffSecDevicePKey key = (GiKbBuffSecDevicePKey)(schema.getGiKbBuffFactory().getFactorySecDevice().newPKey());
		key.setRequiredSecUserId( SecUserId );
		key.setRequiredDevName( DevName );
		IGiKbSecDevice buff;
		if( dictByPKey.containsKey( key ) ) {
			buff = dictByPKey.get( key );
		}
		else {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecDevice readRec( IGiKbAuthorization Authorization,
		UUID SecUserId,
		String DevName )
	{
		GiKbBuffSecDevicePKey key = (GiKbBuffSecDevicePKey)(schema.getGiKbBuffFactory().getFactorySecDevice().newPKey());
		key.setRequiredSecUserId( SecUserId );
		key.setRequiredDevName( DevName );
		return( readRec( Authorization, key ) );
	}

	@Override
	public IGiKbSecDevice readRec( IGiKbAuthorization Authorization,
		IGiKbSecDevicePKey PKey )
	{
		final String S_ProcName = "GiKbRamSecDevice.readRec";
		IGiKbSecDevice buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbSecDevice.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecDevice lockRec( IGiKbAuthorization Authorization,
		IGiKbSecDevicePKey PKey )
	{
		final String S_ProcName = "lockRec";
		IGiKbSecDevice buff = readDerived( Authorization, PKey );
		if( ( buff != null ) && ( buff.getClassCode() != IGiKbSecDevice.CLASS_CODE ) ) {
			buff = null;
		}
		return( buff );
	}

	@Override
	public IGiKbSecDevice[] readAllRec( IGiKbAuthorization Authorization )
	{
		final String S_ProcName = "GiKbRamSecDevice.readAllRec";
		IGiKbSecDevice buff;
		ArrayList<IGiKbSecDevice> filteredList = new ArrayList<IGiKbSecDevice>();
		IGiKbSecDevice[] buffList = readAllDerived( Authorization );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecDevice.CLASS_CODE ) ) {
				filteredList.add( buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecDevice[0] ) );
	}

	@Override
	public IGiKbSecDevice readRecByIdIdx( IGiKbAuthorization Authorization,
		UUID SecUserId,
		String DevName )
	{
		final String S_ProcName = "GiKbRamSecDevice.readRecByIdIdx() ";
		IGiKbSecDevice buff = readDerivedByIdIdx( Authorization,
			SecUserId,
			DevName );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecDevice.CLASS_CODE ) ) {
			return( (IGiKbSecDevice)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbSecDevice readRecByNameIdx( IGiKbAuthorization Authorization,
		UUID SecUserId,
		String DevName )
	{
		final String S_ProcName = "GiKbRamSecDevice.readRecByNameIdx() ";
		IGiKbSecDevice buff = readDerivedByNameIdx( Authorization,
			SecUserId,
			DevName );
		if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecDevice.CLASS_CODE ) ) {
			return( (IGiKbSecDevice)buff );
		}
		else {
			return( null );
		}
	}

	@Override
	public IGiKbSecDevice[] readRecByUserIdx( IGiKbAuthorization Authorization,
		UUID SecUserId )
	{
		final String S_ProcName = "GiKbRamSecDevice.readRecByUserIdx() ";
		IGiKbSecDevice buff;
		ArrayList<IGiKbSecDevice> filteredList = new ArrayList<IGiKbSecDevice>();
		IGiKbSecDevice[] buffList = readDerivedByUserIdx( Authorization,
			SecUserId );
		for( int idx = 0; idx < buffList.length; idx ++ ) {
			buff = buffList[idx];
			if( ( buff != null ) && ( buff.getClassCode() == IGiKbSecDevice.CLASS_CODE ) ) {
				filteredList.add( (IGiKbSecDevice)buff );
			}
		}
		return( filteredList.toArray( new IGiKbSecDevice[0] ) );
	}

	@Override
	public IGiKbSecDevice updateSecDevice( IGiKbAuthorization Authorization,
		IGiKbSecDevice iBuff )
	{
		GiKbBuffSecDevice Buff = (GiKbBuffSecDevice)ensureRec(iBuff);
		GiKbBuffSecDevicePKey pkey = (GiKbBuffSecDevicePKey)(schema.getGiKbBuffFactory().getFactorySecDevice().newPKey());
		pkey = (GiKbBuffSecDevicePKey)Buff.getPKey();
		GiKbBuffSecDevice existing = dictByPKey.get( pkey );
		if( existing == null ) {
			throw new CFStaleCacheDetectedException( getClass(),
				"updateSecDevice",
				"Existing record not found",
				"Existing record not found",
				"SecDevice",
				"SecDevice",
				pkey );
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() ) {
			throw new CFCollisionDetectedException( getClass(),
				"updateSecDevice",
				pkey );
		}
		Buff.setRequiredRevision( Buff.getRequiredRevision() + 1 );
		GiKbBuffSecDeviceByNameIdxKey existingKeyNameIdx = (GiKbBuffSecDeviceByNameIdxKey)schema.getGiKbBuffFactory().getFactorySecDevice().newByNameIdxKey();
		existingKeyNameIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );
		existingKeyNameIdx.setRequiredDevName( existing.getRequiredDevName() );

		GiKbBuffSecDeviceByNameIdxKey newKeyNameIdx = (GiKbBuffSecDeviceByNameIdxKey)schema.getGiKbBuffFactory().getFactorySecDevice().newByNameIdxKey();
		newKeyNameIdx.setRequiredSecUserId( Buff.getRequiredSecUserId() );
		newKeyNameIdx.setRequiredDevName( Buff.getRequiredDevName() );

		GiKbBuffSecDeviceByUserIdxKey existingKeyUserIdx = (GiKbBuffSecDeviceByUserIdxKey)schema.getGiKbBuffFactory().getFactorySecDevice().newByUserIdxKey();
		existingKeyUserIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );

		GiKbBuffSecDeviceByUserIdxKey newKeyUserIdx = (GiKbBuffSecDeviceByUserIdxKey)schema.getGiKbBuffFactory().getFactorySecDevice().newByUserIdxKey();
		newKeyUserIdx.setRequiredSecUserId( Buff.getRequiredSecUserId() );

		// Check unique indexes

		if( ! existingKeyNameIdx.equals( newKeyNameIdx ) ) {
			if( dictByNameIdx.containsKey( newKeyNameIdx ) ) {
				throw new CFUniqueIndexViolationException( getClass(),
					"updateSecDevice",
					"SecDeviceNameIdx",
					"SecDeviceNameIdx",
					newKeyNameIdx );
			}
		}

		// Validate foreign keys

		{
			boolean allNull = true;

			if( allNull ) {
				if( null == schema.getTableSecUser().readDerivedByIdIdx( Authorization,
						Buff.getRequiredSecUserId() ) )
				{
					throw new CFUnresolvedRelationException( getClass(),
						"updateSecDevice",
						"Container",
						"Container",
						"SecDeviceSecUser",
						"SecDeviceSecUser",
						"SecUser",
						"SecUser",
						null );
				}
			}
		}

		// Update is valid

		Map< GiKbBuffSecDevicePKey, GiKbBuffSecDevice > subdict;

		dictByPKey.remove( pkey );
		dictByPKey.put( pkey, Buff );

		dictByNameIdx.remove( existingKeyNameIdx );
		dictByNameIdx.put( newKeyNameIdx, Buff );

		subdict = dictByUserIdx.get( existingKeyUserIdx );
		if( subdict != null ) {
			subdict.remove( pkey );
		}
		if( dictByUserIdx.containsKey( newKeyUserIdx ) ) {
			subdict = dictByUserIdx.get( newKeyUserIdx );
		}
		else {
			subdict = new HashMap< GiKbBuffSecDevicePKey, GiKbBuffSecDevice >();
			dictByUserIdx.put( newKeyUserIdx, subdict );
		}
		subdict.put( pkey, Buff );

		return(Buff);
	}

	@Override
	public void deleteSecDevice( IGiKbAuthorization Authorization,
		IGiKbSecDevice iBuff )
	{
		final String S_ProcName = "GiKbRamSecDeviceTable.deleteSecDevice() ";
		GiKbBuffSecDevice Buff = (GiKbBuffSecDevice)ensureRec(iBuff);
		int classCode;
		GiKbBuffSecDevicePKey pkey = (GiKbBuffSecDevicePKey)(Buff.getPKey());
		GiKbBuffSecDevice existing = dictByPKey.get( pkey );
		if( existing == null ) {
			return;
		}
		if( existing.getRequiredRevision() != Buff.getRequiredRevision() )
		{
			throw new CFCollisionDetectedException( getClass(),
				"deleteSecDevice",
				pkey );
		}
		GiKbBuffSecDeviceByNameIdxKey keyNameIdx = (GiKbBuffSecDeviceByNameIdxKey)schema.getGiKbBuffFactory().getFactorySecDevice().newByNameIdxKey();
		keyNameIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );
		keyNameIdx.setRequiredDevName( existing.getRequiredDevName() );

		GiKbBuffSecDeviceByUserIdxKey keyUserIdx = (GiKbBuffSecDeviceByUserIdxKey)schema.getGiKbBuffFactory().getFactorySecDevice().newByUserIdxKey();
		keyUserIdx.setRequiredSecUserId( existing.getRequiredSecUserId() );

		// Validate reverse foreign keys

		// Delete is valid
		Map< GiKbBuffSecDevicePKey, GiKbBuffSecDevice > subdict;

		dictByPKey.remove( pkey );

		dictByNameIdx.remove( keyNameIdx );

		subdict = dictByUserIdx.get( keyUserIdx );
		subdict.remove( pkey );

	}
	@Override
	public void deleteSecDeviceByIdIdx( IGiKbAuthorization Authorization,
		UUID SecUserId,
		String DevName )
	{
		GiKbBuffSecDevicePKey key = (GiKbBuffSecDevicePKey)(schema.getGiKbBuffFactory().getFactorySecDevice().newPKey());
		key.setRequiredSecUserId( SecUserId );
		key.setRequiredDevName( DevName );
		deleteSecDeviceByIdIdx( Authorization, key );
	}

	@Override
	public void deleteSecDeviceByIdIdx( IGiKbAuthorization Authorization,
		IGiKbSecDevicePKey PKey )
	{
		GiKbBuffSecDevicePKey key = (GiKbBuffSecDevicePKey)(schema.getGiKbBuffFactory().getFactorySecDevice().newPKey());
		key.setRequiredSecUserId( PKey.getRequiredSecUserId() );
		key.setRequiredDevName( PKey.getRequiredDevName() );
		GiKbBuffSecDevicePKey argKey = key;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		GiKbBuffSecDevice cur;
		LinkedList<GiKbBuffSecDevice> matchSet = new LinkedList<GiKbBuffSecDevice>();
		Iterator<GiKbBuffSecDevice> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecDevice> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecDevice)(schema.getTableSecDevice().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecUserId(),
				cur.getRequiredDevName() ));
			deleteSecDevice( Authorization, cur );
		}
	}

	@Override
	public void deleteSecDeviceByNameIdx( IGiKbAuthorization Authorization,
		UUID argSecUserId,
		String argDevName )
	{
		GiKbBuffSecDeviceByNameIdxKey key = (GiKbBuffSecDeviceByNameIdxKey)schema.getGiKbBuffFactory().getFactorySecDevice().newByNameIdxKey();
		key.setRequiredSecUserId( argSecUserId );
		key.setRequiredDevName( argDevName );
		deleteSecDeviceByNameIdx( Authorization, key );
	}

	@Override
	public void deleteSecDeviceByNameIdx( IGiKbAuthorization Authorization,
		IGiKbSecDeviceByNameIdxKey argKey )
	{
		GiKbBuffSecDevice cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecDevice> matchSet = new LinkedList<GiKbBuffSecDevice>();
		Iterator<GiKbBuffSecDevice> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecDevice> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecDevice)(schema.getTableSecDevice().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecUserId(),
				cur.getRequiredDevName() ));
			deleteSecDevice( Authorization, cur );
		}
	}

	@Override
	public void deleteSecDeviceByUserIdx( IGiKbAuthorization Authorization,
		UUID argSecUserId )
	{
		GiKbBuffSecDeviceByUserIdxKey key = (GiKbBuffSecDeviceByUserIdxKey)schema.getGiKbBuffFactory().getFactorySecDevice().newByUserIdxKey();
		key.setRequiredSecUserId( argSecUserId );
		deleteSecDeviceByUserIdx( Authorization, key );
	}

	@Override
	public void deleteSecDeviceByUserIdx( IGiKbAuthorization Authorization,
		IGiKbSecDeviceByUserIdxKey argKey )
	{
		GiKbBuffSecDevice cur;
		boolean anyNotNull = false;
		anyNotNull = true;
		if( ! anyNotNull ) {
			return;
		}
		LinkedList<GiKbBuffSecDevice> matchSet = new LinkedList<GiKbBuffSecDevice>();
		Iterator<GiKbBuffSecDevice> values = dictByPKey.values().iterator();
		while( values.hasNext() ) {
			cur = values.next();
			if( argKey.equals( cur ) ) {
				matchSet.add( cur );
			}
		}
		Iterator<GiKbBuffSecDevice> iterMatch = matchSet.iterator();
		while( iterMatch.hasNext() ) {
			cur = iterMatch.next();
			cur = (GiKbBuffSecDevice)(schema.getTableSecDevice().readDerivedByIdIdx( Authorization,
				cur.getRequiredSecUserId(),
				cur.getRequiredDevName() ));
			deleteSecDevice( Authorization, cur );
		}
	}
}
